package utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import erp.com.pages.AdminLoginPage;
import erp.com.pages.AdminLogoutPage;

public class Config {
public static Properties conpro ;
public static WebDriver driver;


@BeforeMethod
public static void setUp() throws Throwable, IOException{
	
	
	
	conpro= new Properties();
	conpro.load(new FileInputStream("./PropertyFile/Environment.properties"));
	if(conpro.getProperty("Browser").equalsIgnoreCase("chrome"))
		
	{
		driver= new ChromeDriver();
		AdminLoginPage  login= new AdminLoginPage(driver);
		driver.manage().window().maximize();
		driver.get(conpro.getProperty("Url"));
		//call login method  from Adminlogin page class
		login.ERP_Login("admin","master");
	}
	else if(conpro.getProperty("Browser").equalsIgnoreCase("firefox"))
			 
		{
			driver= new FirefoxDriver();
			AdminLoginPage  login= new AdminLoginPage(driver);
			driver.manage().window().maximize();
			driver.get(conpro.getProperty("Url"));
			//call login method  from Adminlogin page class
			login.ERP_Login("admin","master");
		}
		
	else 
	{
		try {
			throw new IllegalArgumentException("Browser is not matching");
		}
		catch (IllegalArgumentException e)
		{
			Reporter.log(e.getMessage(), true);
			
		
		}
	}
	
}

@AfterMethod
public static void teardown() throws Throwable {
	AdminLogoutPage logout=new AdminLogoutPage(driver);
	logout.ERP_Logout();
driver.quit();
	
	
}











	
	
}

