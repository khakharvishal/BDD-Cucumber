package stepdefinition;


import org.openqa.selenium.WebDriver;

import com.Pages.CreateAnAccountPage;
import com.Pages.LoginPage;
import com.qa.factory.DriverFactory;
import org.testng.Assert;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CreateAnAccountSteps {
	private WebDriver driver = DriverFactory.getDriver();
	
	private CreateAnAccountPage createAccount = new CreateAnAccountPage(driver);
	private LoginPage loginPage = new LoginPage(driver);
	
	@Given("create an account text should be display")
	public void create_an_account_text_should_be_display() {
	  // Assert.assertTrue(createAccount.CreateAnAccountVisiable());
	}

	@When("user enters emaill address {string}")
	public void user_enters_emaill_address(String emailAddress) {
		createAccount.enterEmail(emailAddress);
	    
	}

	@When("click on create an account button")
	public void click_on_create_an_account_button() {
		createAccount.clickCreateAccount();
	}

	@Then("page user should contains {string}")
	public void page_user_should_contains(String Expected) {
	    String title = loginPage.getLoginpageTitle();
	    if(title.contains(Expected))
		{
			System.out.println("found");
		}

}
}
