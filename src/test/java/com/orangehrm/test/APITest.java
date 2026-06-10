package com.orangehrm.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.orangehrm.utilities.APIUtility;
import com.orangehrm.utilities.ExtentManager;
import com.orangehrm.utilities.RetryAnalyzer;

import io.restassured.response.Response;

public class APITest {
	@Test 
	public void verifyGetUserAPI() {
		// Step1: Define API end point

		String endPoint = "https://jsonplaceholder.typicode.com/users/1";
		ExtentManager.logStep("API Endpoint : " + endPoint);

		// Step2: Send get Request

		ExtentManager.logStep("Sending Get Request to the API");
		Response response = APIUtility.sendGetRequest(endPoint);

		// Step3: Validate Status Code

		ExtentManager.logStep("Validating API response status code");
		boolean isStatusCodeValid = APIUtility.validateStatusCode(response, 200);

		Assert.assertTrue(isStatusCodeValid, "Status code is not as expected");

		if (isStatusCodeValid) {
			ExtentManager.logStepValidationAPI("Status Code Validation Passed!");
		} else {
			ExtentManager.logFailureAPI("Status code validation Failed! ");
		}

		// Step4: Validate username

		ExtentManager.logStep("Validating response from response body for username");
		String userName = APIUtility.getJsonValue(response, "username");
		boolean isUserNameValid = "Bret".equals(userName);

		Assert.assertTrue(isUserNameValid, "Username is not valid");
		if (isUserNameValid) {
			ExtentManager.logStepValidationAPI("Username Validation Failed");
			;
		}

		ExtentManager.logStep("Validating response from response for email");
		String email = APIUtility.getJsonValue(response, "email");
		
		boolean isEmailValid = "Sincere@april.biz".equals(email);

		Assert.assertTrue(isEmailValid, "Email is not valid");
		if (isUserNameValid) {
			ExtentManager.logStepValidationAPI("Email Validation Failed");
			;
		}
	}

}
