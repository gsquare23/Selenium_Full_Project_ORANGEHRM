package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.orangehrm.actionDriver.ActionDriver;
import com.orangehrm.base.BaseClass;

public class HomePage {

	private ActionDriver actionDriver;

	// Define locators using By class

	private By adminTab = By.xpath("//span[text() = 'Admin']");
	private By userIdButton = By.className("oxd-userdropdown-name");
	private By logoutButton = By.xpath("//a[text() = 'Logout']");
	private By orangeHrmLogo = By.xpath("//div[@class = 'oxd-brand-banner']/img");
	
	//Initialize the actionDriver object by passing webDriver instance 
	/*
	 * public HomePage(WebDriver driver) { this.actionDriver = new
	 * ActionDriver(driver); }
	 */
	
	public HomePage(WebDriver driver) {
		this.actionDriver = BaseClass.getActionDriver();
	}
	
	//Method to verify Admin tab is visible
	public boolean isAdminTabVisible() {
		return actionDriver.isDisplayed(adminTab);
	}
	
	//Method to verify logo is visible
		public boolean verifyOrangeHrmLogo() {
			return actionDriver.isDisplayed(orangeHrmLogo);
		}
		
		//Method to perform logout operations
		public void logout() {
			actionDriver.click(userIdButton);
			actionDriver.click(logoutButton);
		}
	
	
	

}
