package PageObjects;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BackgPom {
	public WebDriver ldriver;
	public BackgPom(WebDriver d)
	{
		this.ldriver=d;
	}

	By username=By.xpath("//input[@name='username']");
	By password=By.xpath("//input[@name='password']");
	By login=By.xpath("//button[@type='submit']");
	By MyInfo=By.xpath("(//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name'])[6]");
	By PersonalDetails=By.xpath("//div[@class='orangehrm-edit-employee-content']");
	By DashBoard=By.xpath("(//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name'])[8]");
	By QuickLaunch=By.xpath("(//div[@class='orangehrm-dashboard-widget-header'])[3]/div");
	By user=By.xpath("//i[@class='oxd-icon bi-caret-down-fill oxd-userdropdown-icon']");
	By logout=By.xpath("(//a[@class='oxd-userdropdown-link'])[4]");
	
	
	public void sendUsername(String u) {
		ldriver.findElement(username).sendKeys(u);		
	}
	public void sendPassword(String p) {
		ldriver.findElement(password).sendKeys(p);
		
	}
	public void clickLogin() {
		ldriver.findElement(login).click();
		
	}
	public void clickMyInfo() {
		ldriver.findElement(MyInfo).click();
		
	}
	public void displayPersonalDetails() {
		WebElement personal=ldriver.findElement(PersonalDetails);
		Assert.assertTrue(personal.isDisplayed());
	
	}
	public void clickDashboard() {
		ldriver.findElement(DashBoard).click();
		
	}
	public void displayQuickLaunch() {
		WebElement ql=ldriver.findElement(QuickLaunch);
		Assert.assertTrue(ql.isDisplayed());
	
	}
	public void clickUser() {
		ldriver.findElement(user).click();
		
	}
	public void clickLogout() {
		ldriver.findElement(logout).click();
		
	}
}