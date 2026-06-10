package com.orangehrm.listeners;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

import org.testng.IAnnotationTransformer;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.ITestAnnotation;

import com.orangehrm.base.BaseClass;
import com.orangehrm.utilities.ExtentManager;
import com.orangehrm.utilities.RetryAnalyzer;

public class TestListeners implements ITestListener, IAnnotationTransformer{

	// Triggered when a test starts
	@Override
	public void onTestStart(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		// Start Logging in Extent reports
		ExtentManager.startTest(testName);
		ExtentManager.logStep("Test Started: " + testName);
	}

	@Override
	public void transform(ITestAnnotation annotation, Class testClass, Constructor testConstructor, Method testMethod) {
		
		
		annotation.setRetryAnalyzer(RetryAnalyzer.class);
		
	}

	// Triggered when a Test Succeeds
	@Override
	public void onTestSuccess(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		if(!result.getTestClass().getName().toLowerCase().contains("api")) {
			ExtentManager.logStepWithScreenshot(BaseClass.getDriver(), "Test Passed Successfully ",
					"Test End: " + testName + " - Test Passed");
		}
		else {
			ExtentManager.logStepValidationAPI("Test End: " + testName + " - Test Passed");
		}
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		String failureMessage = result.getThrowable().getMessage();
		ExtentManager.logStep(failureMessage);
		if(!result.getTestClass().getName().toLowerCase().contains("api")) {
			ExtentManager.logFailure(BaseClass.getDriver(), "Test Failed ", "Test End: " + testName + " - Test Failed");
		}
		else {
			ExtentManager.logFailureAPI("Test End: " + testName + " - Test Failed");
		}
		
		

	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		ExtentManager.logSkip("Test Skipped " + testName);

	}

	// Triggered when suite starts
	@Override
	public void onStart(ITestContext context) {
		ExtentManager.getReporter();
	}

	// Triggered when suite End
	@Override
	public void onFinish(ITestContext context) {
		ExtentManager.endTest();
	}

}
