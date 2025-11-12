package stepdefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HealthInsurance{
	@Given("I am on Homepage")
	public void i_am_on_homepage() {
	    System.out.println("I am on Homepage");
	}

	@When("I click on get started button")
	public void i_click_on_get_started_button() {
	   System.out.println("I click on get started button");
	}

	@When("I click on next button")
	public void i_click_on_next_button() {
	   System.out.println("I click on next button");
	}

	@When("I provide age as {string} and click on next button")
	public void i_provide_age_as_and_click_on_next_button(String string) {
	    System.out.println("I provide age as {string} and click on next button");
	}

	@When("I provide picode as {string} and mobile no as {string} and click on continue button")
	public void i_provide_picode_as_and_mobile_no_as_and_click_on_continue_button(String string, String string2) {
		System.out.println("I provide picode as {string} and mobile no as {string} and click on continue button");
	}
	
	    

	@Then("matching health insurance plans should be displayed as {string}")
	public void matching_health_insurance_plans_should_be_displayed_as(String string) {
	   System.out.println("matching health insurance plans should be displayed as {string}");	}

	
}



