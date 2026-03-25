package TestCases;

import org.testng.annotations.Test;

import TestBase.BaseClass;
import pageobjects.LoginPage;

public class TC001_Login extends BaseClass {
	
	@Test
	public void login() {
		logger.info("****** Startign TC001_Login *****");
		
		LoginPage lp=new LoginPage(driver);
		lp.fillusermail(p.getProperty("email"));
		lp.password(p.getProperty("password"));
		lp.login();
		
	}

}
