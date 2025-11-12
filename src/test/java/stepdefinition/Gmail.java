package stepdefinition;

import java.util.List;

import org.testng.Reporter;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Gmail {
	@Given("I am on login page")
	public void i_am_on_login_page() {
	   Reporter.log("I am on login page", true);
	}

	@When("I provide details and click on login button")
	public void i_provide_details_and_click_on_login_button(io.cucumber.datatable.DataTable dataTable) {
		List<List<String>> testListdata = dataTable.asLists();
		List<String> user1 = testListdata.get(1);
		String username1 = user1.get(0);
		String password1 = user1.get(1);
		String msg1 = user1.get(2);
		Reporter.log(username1, true);
		Reporter.log(password1, true);
		Reporter.log(msg1, true);
		
		
	
	   
	}

	@Then("I should navigate to index")
	public void i_should_navigate_to_index() {
	    Reporter.log("I should navigate to index", true);
	}



}
