package com.StepDefinationLayer;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefination {
	
	//using Hooks annotation
	
	@Before(order =1)
	public void abc()
	{
		System.out.println("Before hooks - order 1");
	}
	@Before(order =2)
	public void abc1()
	{
		System.out.println("Before hooks - order 2");
	}
	@After(order =1)
	public void abc2()
	{
		System.out.println("After hooks - order 1");
	}
	@After(order =1)
	public void abc3()
	{
		System.out.println("After hooks - order 1");
	}
	
	
	
	@When("user is on google home page")
	public void user_is_on_google_home_page() {
		System.out.println("google scenario step 1");
	}

	@Then("user validate google title page")
	public void user_validate_google_title_page() {		System.out.println("google scenario step 2");

	}

	@Then("user validate google url")
	public void user_validate_google_url() {		System.out.println("google scenario step 3");

	}

	@When("user is on facebook home page")
	public void user_is_on_facebook_home_page() {		System.out.println("facebook scenario step 1");

	}

	@Then("user validate facebook title page")
	public void user_validate_facebook_title_page() {System.out.println("facebook scenario step 2");
	}

	@Then("user validate facebook url")
	public void user_validate_facebook_url() {System.out.println("facebook scenario step 3");
	}

}
