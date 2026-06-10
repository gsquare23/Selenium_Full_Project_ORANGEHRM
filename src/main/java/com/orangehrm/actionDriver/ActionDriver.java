package com.orangehrm.actionDriver;

import java.time.Duration;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.orangehrm.base.BaseClass;
import com.orangehrm.utilities.ExtentManager;

public class ActionDriver {

	private WebDriver driver;
	private WebDriverWait wait;
	public static final Logger logger = BaseClass.logger;

	public ActionDriver(WebDriver driver) {
		this.driver = driver;
		long waitTime = Long.parseLong(BaseClass.getProp().getProperty("explicitWait"));
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(waitTime));
	}

	// Method to click an element
	public void click(By by) {
		
		String elementDescription = getElementDescription(by);
		try {
			applyBorder(by, "green");
			waitforElementToBeClickable(by);
			driver.findElement(by).click();
			ExtentManager.logStep("Clicked an element --->" + elementDescription);
			logger.info("Clicked an element --->" + elementDescription);
		} catch (Exception e) {
			applyBorder(by, "red");
			System.out.println("unable to Click element: " + e.getMessage());
			ExtentManager.logFailure(BaseClass.getDriver(), "Unable to Click element:",
					elementDescription + "_unable to click");
			logger.error("unable to Click element");
		}
	}

	// Method to enter text into an input field
	public void enterText(By by, String value) {
		try {
			applyBorder(by, "green");
			waitforElementToBeVisible(by);
			driver.findElement(by).clear();
			driver.findElement(by).sendKeys(value);
			logger.info("Entered text: " + getElementDescription(by) + "--->" + value);
		} catch (Exception e) {
			applyBorder(by, "red");
			logger.error("Unable to enter the value:" + e.getMessage());
		}
	}

	// Method to get text from input box
	public String getText(By by) {
		try {
			applyBorder(by, "green");
			waitforElementToBeVisible(by);
			return driver.findElement(by).getText();
		} catch (Exception e) {
			applyBorder(by, "red");
			logger.error("Unable to get text: " + e.getMessage());
			return "";
		}
	}

	// Method to compare two text
	public boolean compareText(By by, String expectedText) {
		try {
			waitforElementToBeVisible(by);
			String actualText = driver.findElement(by).getText();
			if (expectedText.equals(actualText)) {
				applyBorder(by, "green");
				ExtentManager.logStepWithScreenshot(BaseClass.getDriver(), "Compare Text",
						"Text Verified successfully!" + actualText + " equals" + expectedText);
				logger.info("Text are Matching: " + actualText + " equals " + expectedText);
				return true;
			} else {
				applyBorder(by, "red");
				logger.error("Text are not Matching: " + actualText + " not equals " + expectedText);
				ExtentManager.logFailure(BaseClass.getDriver(), "Text Comparision  Failed! ",
						"Text Comparision  Failed!" + actualText + " not equals" + expectedText);

				return false;
			}
		} catch (Exception e) {
			applyBorder(by, "red");
			logger.error("Unable to compareTexts: " + e.getMessage());
		}
		return false;
	}

	// Wait for the page to load
	public void waitForPageLoad(int timeOutInSec) {
		try {
			wait.withTimeout(Duration.ofSeconds(timeOutInSec)).until(WebDriver -> ((JavascriptExecutor) WebDriver)
					.executeScript("return document.readyState").equals("complete"));
			logger.info("Page load successfully ");
		} catch (Exception e) {
			logger.error("Page did not laod within " + timeOutInSec + " seconds. Exception:" + e.getMessage());
		}
	}

	// Scroll to Element
	public void scrollToElement(By by) {
		try {
			applyBorder(by, "green");
			JavascriptExecutor js = (JavascriptExecutor) driver;
			WebElement element = driver.findElement(by);
			js.executeScript("arguments[0],scrollIntoView(true);", element);
		} catch (Exception e) {
			applyBorder(by, "red");
			logger.error("Unable to locate element: " + e.getMessage());
		}
	}

	// Method to check if an element is displayed
	public boolean isDisplayed(By by) {
		try {
			applyBorder(by, "green");
			waitforElementToBeVisible(by);
			logger.info("Element is displayed : " + getElementDescription(by));
			ExtentManager.logStep("Element is displayed : " + getElementDescription(by));
			ExtentManager.logStepWithScreenshot(BaseClass.getDriver(), "Element is displayed: ",
					"Element is displayed: " + getElementDescription(by));
			return driver.findElement(by).isDisplayed();
		} catch (Exception e) {
			applyBorder(by, "red");
			ExtentManager.logFailure(BaseClass.getDriver(), "Element is not displayed: ",
					"Element is not displayed: " + getElementDescription(by));
			logger.error("Element is not displayed: " + e.getMessage());
			return false;
		}

	}

	// Wait for Element to be clickable
	private void waitforElementToBeClickable(By by) {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(by));
		} catch (Exception e) {
			logger.error("element is not clickable: " + e.getMessage());
		}
	}

	// Wait for Element to be visible
	private void waitforElementToBeVisible(By by) {
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(by));
		} catch (Exception e) {
			logger.error("element is not visible: " + e.getMessage());
		}
	}

	// Method to get the description of an Element

	public String getElementDescription(By locator) {
		// Check for null driver or locator to avoid null pointer exception
		if (driver == null) {
			return "driver is null";
		}
		if (locator == null) {
			return "locator is null";
		}

		try {
			// Find the element using locator
			WebElement element = driver.findElement(locator);

			// Get Element description

			String name = element.getDomAttribute("name");
			String id = element.getDomAttribute("id");
			String text = element.getText();
			String className = element.getDomAttribute("class");
			String placeHolder = element.getDomAttribute("placeholder");

			// Return the description based on Element attributes
			if (isNotEmpty(name)) {
				return "Element with name: " + name;
			} else if (isNotEmpty(id)) {
				return "Element with id: " + id;
			} else if (isNotEmpty(text)) {
				return "Element with text: " + truncate(text, 50);
			} else if (isNotEmpty(className)) {
				return "Element with className: " + className;
			} else if (isNotEmpty(placeHolder)) {
				return "Element with placeHolder: " + placeHolder;
			}
		} catch (Exception e) {
			logger.error("unable to describe the element");
		}
		return "Unable to describe the element";

	}

	// Utility method to check a String is not null or empty
	private boolean isNotEmpty(String value) {
		return value != null && !value.isEmpty();
	}

	// Utility method to truncate long string
	private String truncate(String value, int maxlength) {
		if (value == null || value.length() <= maxlength) {
			return value;
		}
		return value.substring(0, maxlength) + "...";
	}

	// Utility method to Border an element
	public void applyBorder(By by, String color) {
		try {
			// Locate the Element
			WebElement element = driver.findElement(by);
			// Apply the border
			String script = "arguments[0].style.border='3px solid " + color + "'";
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript(script, element);
			logger.info("Applied the border with color " + color + " to element " + getElementDescription(by));
		} catch (Exception e) {
			logger.warn("Failed to apply the border to an element" + getElementDescription(by), e);
		}

	}

}
