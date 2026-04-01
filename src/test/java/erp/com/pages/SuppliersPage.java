package erp.com.pages;

import java.time.Duration;

import org.apache.commons.math3.analysis.function.Add;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;

public class SuppliersPage {
WebDriver driver;
@FindBy(xpath = "(//a[contains(text(),'Suppliers')])[2]") WebElement click_Supplier;
@FindBy(xpath = "(//span[@data-caption='Add'])[1]") WebElement click_AddIcon;
@FindBy(xpath = "//input[@id='x_Supplier_Number']") WebElement Capture_Snumber;
@FindBy(xpath = "//input[@id='x_Supplier_Name']") WebElement Enter_SupplierName;
@FindBy(xpath = "//textarea[@id='x_Address']") WebElement Enter_Address;
@FindBy(xpath = "//input[@id='x_City']") WebElement Enter_City;
@FindBy(xpath = "//input[@id='x_Country']") WebElement Enter_Country;
@FindBy(xpath = "//input[@id='x_Contact_Person']") WebElement Enter_ContactPerson;
@FindBy(xpath = "//input[@id='x_Phone_Number']") WebElement Enter_PhoneNumber;
@FindBy(xpath = "//input[@id='x__Email']") WebElement Enter_Email;
@FindBy(xpath = "//input[@id='x_Mobile_Number']") WebElement Enter_MobileNumber;
@FindBy(xpath = "//textarea[@id='x_Notes']") WebElement Enter_Notes;
@FindBy(id = "btnAction") WebElement Click_AddBtn;
@FindBy(xpath = "//button[normalize-space()='OK!']") WebElement click_ConfirmOk;
@FindBy(xpath = "(//button[starts-with(text(),'OK')])[6]") WebElement click_AlertOk;
@FindBy(xpath = "//span[@data-caption='Search']") WebElement click_SearchPanel;
@FindBy(xpath = "//input[@id='psearch']") WebElement Enter_SearchTextbox;
@FindBy(xpath = "//button[@id='btnsubmit']") WebElement Click_SearchBtn;
@FindBy(id="tbl_a_supplierslist") WebElement webtable;

public SuppliersPage(WebDriver driver)
{
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
//method for supplier creation
public boolean Erp_AddSuppier(String sname,String Address,String City,String Country,String cperson,
		String pnumber,String Email,String mnumber,String notes) throws Throwable
{
	WebDriverWait mywait = new WebDriverWait(driver, Duration.ofSeconds(10));
	//wait for supplier link
	mywait.until(ExpectedConditions.visibilityOf(this.click_Supplier));
	this.click_Supplier.click();
	mywait.until(ExpectedConditions.visibilityOf(this.click_AddIcon));
	this.click_AddIcon.click();
	mywait.until(ExpectedConditions.visibilityOf(this.Capture_Snumber));
	String Exp_Num = this.Capture_Snumber.getAttribute("value");
	this.Enter_SupplierName.sendKeys(sname);
	this.Enter_Address.sendKeys(Address);
	this.Enter_City.sendKeys(City);
	this.Enter_Country.sendKeys(Country);
	this.Enter_ContactPerson.sendKeys(cperson);
	this.Enter_PhoneNumber.sendKeys(pnumber);
	this.Enter_Email.sendKeys(Email);
	this.Enter_MobileNumber.sendKeys(mnumber);
	this.Enter_Notes.sendKeys(notes);
	this.Click_AddBtn.sendKeys(Keys.ENTER);
	mywait.until(ExpectedConditions.visibilityOf(this.click_ConfirmOk));
	this.click_ConfirmOk.click();
	Thread.sleep(2000);
	this.click_AlertOk.click();
	Thread.sleep(2000);
	if(!this.Enter_SearchTextbox.isDisplayed())
		this.click_SearchPanel.click();
	Thread.sleep(1000);
	this.Enter_SearchTextbox.clear();
	this.Enter_SearchTextbox.sendKeys(Exp_Num);
	Thread.sleep(1000);
	this.Click_SearchBtn.click();
	Thread.sleep(2000);
	String Act_Num = driver.findElement(By.xpath("//table[@class='table ewTable']/tbody/tr[1]/td[6]/div/span/span")).getText();
	Reporter.log(Exp_Num+"    "+Act_Num,true);
	if(Act_Num.equals(Exp_Num))
	{
		return true;
	}
	else
	{
		return false;
	}
	
	
	
}
}














