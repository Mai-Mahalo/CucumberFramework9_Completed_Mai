package com.neotech.steps;

import com.neotech.utils.CommonMethods;
import com.neotech.utils.ConfigsReader;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps extends CommonMethods {


	@Given("I open the HRM application")
	public void i_open_the_hrm_application() {
		setUp();
	}

	@When("I enter valid username")
	public void i_enter_valid_username() {
		sendText(loginPage.username, ConfigsReader.getProperty("username"));
	}

	@When("I enter valid password")
	public void i_enter_valid_password() {
		sendText(loginPage.password, ConfigsReader.getProperty("password"));
	}

	@When("I click on the login button")
	public void i_click_on_the_login_button() {
		click(loginPage.loginBtn);
	}

	@Then("I should be redirected to the dashboard")
	public void i_should_be_redirected_to_the_dashboard() {
		String expected = "Jacqueline White";
		String actual = dashboardPage.accountName.getText();

		if (actual.equals(expected)) {
			System.out.println("TEST successful. User is on the dashboard.");
		} else {
			System.out.println("TEST failed. User is not on the dashboard.");
		}
	}

	@Then("I quit the browser")
	public void i_quit_the_browser() {
		tearDown();
	}

	@When("I enter invalid password")
	public void i_enter_invalid_password() {
		sendText(loginPage.password, "invalidPassword");
	}

	@Then("I should see Invalid Credentials message")
	public void i_should_see_invalid_credentials_message() {
		String expectedMessage = "Invalid Credentials";
		String actualMessage = loginPage.invalidPassword.getText();

		if (actualMessage.equals(expectedMessage)) {
			System.out.println("TEST successful. Invalid credentials message is displayed.");
		} else {
			System.out.println("TEST failed. Invalid credentials message is not displayed.");
		}
	}

}
