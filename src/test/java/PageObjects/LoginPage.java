package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver ldriver;
	public LoginPage(WebDriver rdriver)
	{
		ldriver=rdriver;
		PageFactory.initElements(rdriver,this);
		}
	
	@FindBy(id="Email")
	WebElement usname;
	
	@FindBy(id="Password")
	WebElement passwrd;
	
	@FindBy(xpath="//button[text()='Log in']")
	WebElement lgnbtn;
	
	@FindBy(linkText="Logout")
	WebElement logoutbtn;
	
	public void setusername(String uname)
	{
		usname.clear();
		usname.sendKeys(uname);
		}
	public void setpass(String psw)
	{
		passwrd.clear();
		passwrd.sendKeys(psw);
     }
	public void clickLogin()
	{
		lgnbtn.click();
	}
	public void clickLogout()
	{
		logoutbtn.click();
	}
	
}