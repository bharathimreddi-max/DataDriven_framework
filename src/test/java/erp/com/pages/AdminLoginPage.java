package erp.com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AdminLoginPage {
	WebDriver driver;
	public AdminLoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	//define Locators for login
	@FindBy(xpath = "//input[@id='username']") WebElement objuser;
	@FindBy(xpath = "//input[@id='password']") WebElement Objpass;
	@FindBy(xpath = "//button[@id='btnsubmit']") WebElement ObjLogin;
		//method for login
	public void ERP_Login(String user,String pass) throws Throwable
	{
		Thread.sleep(1000);
		this.objuser.clear();
		this.objuser.sendKeys(user);
		Thread.sleep(1000);
		this.Objpass.clear();
		this.Objpass.sendKeys(pass);
		Thread.sleep(1000);
		this.ObjLogin.click();
		
	}
	
}
