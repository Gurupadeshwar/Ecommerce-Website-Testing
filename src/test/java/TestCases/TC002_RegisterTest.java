package TestCases;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import TestBase.BaseClass;
import pageobjects.RegisterPage;

public class TC002_RegisterTest extends BaseClass{

	@Test
	public void register() {
		RegisterPage rp= new RegisterPage(driver);
		rp.registerbtn();
		rp.firstname(randomeString());
		rp.lastname(randomeString());
		rp.email(randomeString()+"@gmail.com");
		rp.phoneno(randomeNumber());
		rp.maleradio();
		rp.dropoccupation("Student");
		
		String samepassword=randomeAlphaNumeric();
		rp.password("G!1"+samepassword);
		rp.cnfpassword("G!1"+samepassword);
		rp.chkbox();
		rp.register();
		 boolean result = rp.isAccountCreated();

	        Assert.assertTrue(result, "Account registration failed");
		
		
	}
	
}
