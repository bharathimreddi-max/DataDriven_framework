package driverFactory;

import org.testng.Reporter;
import org.testng.annotations.Test;

import erp.com.pages.Customerspage;
import erp.com.pages.SuppliersPage;
import utils.Config;
import utils.ExcelFileUtil;

public class AppTest extends Config{
String inputpath ="./DataTables/firstexcel.xlsx";
String supplieroutput ="./DataTables/supplierResults.xlsx";
String customeroutput ="./DataTables/customerResults.xlsx";


@Test(enabled = true)
public void supplier_Test() throws Throwable
{
	SuppliersPage sup = new SuppliersPage(driver);
	ExcelFileUtil xl = new ExcelFileUtil(inputpath);
	
	//give excel sheet name//
	
	int rc = xl.rowCount("Supplier");
	Reporter.log("No of rows in supplier sheet  "+rc,true);
	for(int i=1;i<=rc;i++)
	{
		String sname = xl.getCellData("Supplier", i, 0);
		String address = xl.getCellData("Supplier", i, 1);
		String city = xl.getCellData("Supplier", i, 2);
		String country = xl.getCellData("Supplier", i, 3);
		String cperson = xl.getCellData("Supplier", i, 4);
		String pnumber = xl.getCellData("Supplier", i, 5);
		String email = xl.getCellData("Supplier", i, 6);
		String mnumber = xl.getCellData("Supplier", i, 7);
		String notes = xl.getCellData("Supplier", i, 8);
		boolean res = sup.Erp_AddSuppier(sname, address, city, country, cperson, pnumber, email, mnumber, notes);
		if(res)
		{
			xl.setCelldata("Supplier", i, 9, "pass", supplieroutput);
		}
		else
		{
			xl.setCelldata("Supplier", i, 9, "Fail", supplieroutput);
		}
	}
}
@Test(enabled = true)
public void customer_test() throws Throwable
{
	Customerspage cus = new Customerspage(driver);
	
	ExcelFileUtil xl = new ExcelFileUtil(inputpath);
	//give the excel sheet name//
	int rc = xl.rowCount("Customer");
	Reporter.log("No of rows in customer sheet  "+rc,true);
	for(int i=1;i<=rc;i++)
	{
		String cname = xl.getCellData("Customer", i, 0);
		String address = xl.getCellData("Customer", i, 1);
		String city = xl.getCellData("Customer", i, 2);
		String country = xl.getCellData("Customer", i, 3);
		String cperson = xl.getCellData("Customer", i, 4);
		String pnumber = xl.getCellData("Customer", i, 5);
		String email = xl.getCellData("Customer", i, 6);
		String mnumber = xl.getCellData("Customer", i, 7);
		String notes = xl.getCellData("Customer", i, 8);
		boolean res = cus.Erp_Addcustomer(cname, address, city, country, cperson, pnumber, email, mnumber, notes);
		if(res)
		{
			xl.setCelldata("Customer", i, 9, "Pass", customeroutput);
		}
		else
		{
			xl.setCelldata("Customer", i, 9, "Fail", customeroutput);
		}
		
	}
}
}
