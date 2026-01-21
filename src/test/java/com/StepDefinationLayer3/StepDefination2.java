package com.StepDefinationLayer3;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefination2 {

	
	
	@Given("user open testing browser")
	public void user_open_testing_browser() {System.out.println("Open browser.");
	}

	@When("user enter wrong username")
	public void user_enter_wrong_username() {
		System.out.println("user enter wrong username");
	}

	@When("user enter wrong password")
	public void user_enter_wrong_password() {System.out.println("user enter wrong password");
	}

	@Then("user click on login button and user get error for username and password")
	public void user_click_on_login_button_and_user_get_error_for_username_and_password() {
		System.out.println("user click on login button and get error for username and password");
	}

	@When("user enter correct password")
	public void user_enter_correct_password() {
		System.out.println("user enter correct password");
	}

	@Then("user click on login button and user get error for username")
	public void user_click_on_login_button_and_user_get_error_for_username() {
		System.out.println("user get error for wrong username");
	}

	@When("user enter correct username")
	public void user_enter_correct_username() {
		System.out.println("user enter correct username");
	}

	@Then("user click on login button and user get error for password")
	public void user_click_on_login_button_and_user_get_error_for_password() { System.out.println("user get error for wrong password");
	}
	
	@Then("user click on login button and user is on home page")
	public void user_click_on_login_button_and_user_is_on_home_page() { System.out.println("user successfully login and user is on home page");
	}

}
