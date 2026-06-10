package com.orangehrm.test;

import org.openqa.selenium.devtools.v145.log.Log;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.orangehrm.base.BaseClass;
import com.orangehrm.pages.HomePage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utilities.ExtentManager;

public class LoginPageTest extends BaseClass {

	private LoginPage loginPage;
	private HomePage homePage;

	@BeforeMethod
	public void setupPages() {
		loginPage = new LoginPage(getDriver());
		homePage = new HomePage(getDriver());
	}

	@Test
	public void verifyValidLoginTest() {

		//ExtentManager.startTest("Valid Login Test");  --This has been implemented in TestListener
		System.out.println("Running testMethod1 on Thread: " + Thread.currentThread().getId());
		ExtentManager.logStep("Navigating to Login Page entering username and password");
		loginPage.login("admin", "admin123");
		ExtentManager.logStep("Verifying Admin Tab is visible or not");
		Assert.assertTrue(homePage.isAdminTabVisible(), "Admin Tab is not viisble");
		ExtentManager.logStep("Validation Successfull");
		homePage.logout();
		ExtentManager.logStep("Logged out successfully!");
		staticWait(2);
	}

	@Test
	public void inValidLoginTest() {
		//ExtentManager.startTest("In-Valid Login Test"); --This has been implemented in TestListener
		System.out.println("Running testMethod2 on Thread: " + Thread.currentThread().getId());
		ExtentManager.logStep("Navigating to Login Page entering username and password");
		loginPage.login("admin", "admin");
		String expecctedErrorMessage = "Invalid credentials";

		Assert.assertTrue(loginPage.verifyErrorMessage(expecctedErrorMessage), "Test failed: Invalid Error message");
		ExtentManager.logStep("Validation Successfull");
		ExtentManager.logStep("Logged out successfully!");
	}
}
