package com.StepDefinationLayer2;

import io.cucumber.java.AfterStep;
import io.cucumber.java.BeforeStep;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefination1 {
	
	//using hooks for each step
	
	@BeforeStep
	public void setup()
	{
		System.out.println("BeforeStep - order 1");
	}
	
	@BeforeStep
	public void setup1()
	{
		System.out.println("BeforeStep - order 2");
	}
	
	@AfterStep
	public void setup2()
	{
		System.out.println("AfterStep - order 3");
	}
	
	@AfterStep
	public void setup3()
	{
		System.out.println("AfterStep - order 4");
		System.out.println("=======------------===========-----------======");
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
	
	@When("user is on amezon home page")
	public void user_is_on_amezon_home_page() {System.out.println("amezon scenario step 1");
	}
	
	@Then("user validate amezon title page")
	public void user_validate_amezon_title_page() {System.out.println("amezon scenario step 2");
	}
	
	@Then("user validate amezon url")
	public void user_validate_amezon_url() {System.out.println("amezon scenario step 3");
	}


}
