package PageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class AddCustomer {
    public	WebDriver cdriver;
    String option2="Vendor 2";
    String text;
   
     
    public AddCustomer(WebDriver rdriver)
    {
    	cdriver=rdriver;
    	PageFactory.initElements(rdriver,this);
    }
    By customeMenu=By.xpath("//div[@class='sidebar']//ul[@class='nav nav-pills nav-sidebar flex-column nav-legacy']/li[4]");
    By customerMenuItem=By.xpath("//div[@class='sidebar']//ul[@class='nav nav-pills nav-sidebar flex-column nav-legacy']/li[4]//ul[@class='nav nav-treeview']/li[1]");
    By addNewBtn=By.xpath("//a[@class='btn btn-primary']");
    By email=By.id("Email");
    By psw=By.id("Password");
    By firstName=By.id("FirstName");
    By lastName=By.id("LastName");
    By gender=By.id("Gender_Male");
    By company=By.id("Company");
    By isTax=By.id("IsTaxExempt");
    By customerRoles=By.xpath("//input[@class='select2-search__field']"); 
    By managerVendor=By.id("select2-VendorId-container");
    By mustPassword=By.id("MustChangePassword");
    By adminComment=By.id("AdminComment");
    By savebtn=By.xpath("//button[@class='btn btn-primary'][1]"); 
    By active=By.id("Active");
    By customerMustchngPsw=By.id("MustChangePassword");
    
    
    public void clickCustomerMenu()
    {
    	cdriver.findElement(customeMenu).click();
    }
    public void clickCustomerMenuitem()
    {
    	cdriver.findElement(customerMenuItem).click();
    }
    public void clickAddNewBtn()
    {
    	cdriver.findElement(addNewBtn).click();
    }
    public void enterEmail(String em)
    {
    	cdriver.findElement(email).sendKeys(em) ; 
    	}
    public void enterpass(String ps)
    {
    	cdriver.findElement(psw).sendKeys(ps) ; 
    	}
    public void enterfirstname(String fn)
    {
    	cdriver.findElement(firstName).sendKeys(fn) ; 
    	}
    public void enterlastname(String ln)
    {
    	cdriver.findElement(lastName).sendKeys(ln) ; 
    	}
    
    public void selectGen()
    {
    	cdriver.findElement(gender).click();
    }
    public void enterCompanyName(String cn)
    {
    	cdriver.findElement(company).sendKeys(cn);
    	}
    public void isTax()
    {
    	cdriver.findElement(isTax).click();
    }
    public void clickActive()
    
    {
    	cdriver.findElement(active).click();
    }
    
    public void clickSaveBtn()  
    {
    	cdriver.findElement(savebtn).click();
    }
    public void clickCustMustchngPsw() 
    {
    	cdriver.findElement(customerMustchngPsw).click();
    }
    public void sendAdminComment()
    {
    	cdriver.findElement(adminComment).sendKeys("Test");  	
       }
    }