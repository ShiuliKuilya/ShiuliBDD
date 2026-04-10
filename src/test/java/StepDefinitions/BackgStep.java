package StepDefinitions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import PageObjects.BackgPom;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BackgStep {
	
	public WebDriver driver;
	public BackgPom backp;
	
	
	
	@Given("user launch the chrome browser and enter the url {string}")
	public void user_launch_the_chrome_browser_and_enter_the_url(String url) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		
		driver=new ChromeDriver();
		backp=new BackgPom(driver);
		WebDriverManager.chromedriver().setup();
		driver.get(url);
		Thread.sleep(5000);
	}

	@When("user enters the {string} and {string}")
	public void user_enters_the_username_and_password(String un,String pwd){
		backp.sendUsername(un);
		backp.sendPassword(pwd);
	}

	@When("click on login button")
	public void click_on_login_button() throws InterruptedException {
	    backp.clickLogin();
    Thread.sleep(5000);
	}

	@When("user clicks on My Info link")
	public void user_clicks_on_my_info_link() throws InterruptedException {
	    backp.clickMyInfo();
	    Thread.sleep(5000);
	}

	@When("Verify user is able to see the Personal Details section")
	public void verify_user_is_able_to_see_the_personal_details_section() {
	    backp.displayPersonalDetails();
	}

	@Then("clicks on User logo and logout")
	public void clicks_on_user_logo_and_logout() throws InterruptedException {
	    backp.clickUser();
	    Thread.sleep(5000);
	    backp.clickLogout();
	    Thread.sleep(5000);
	}
	

	@When("user clicks on Dashboard link")
	public void user_clicks_on_dashboard_link() throws InterruptedException {
		backp.clickDashboard();
		Thread.sleep(5000);
	}

	@When("Verify user is able to see the Quick Launch section")
	public void verify_user_is_able_to_see_the_quick_launch_section() {
	    backp.displayQuickLaunch();
	}



}
