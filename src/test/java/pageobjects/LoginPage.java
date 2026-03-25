package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{

	public LoginPage(WebDriver driver) {
		super(driver);
		
	}
	@FindBy(id="userEmail")
	WebElement email;
	
	@FindBy(id="userPassword")
	WebElement pwd;
	
	@FindBy(id="login")
	WebElement lgnbtn;
	
	@FindBy(xpath="//a[normalize-space()='Forgot password?']")
	WebElement fgtpwd;
	
	@FindBy(xpath="//p[@class='login-wrapper-footer-text']")
	WebElement dnthvacct;
	
	public void fillusermail(String mail) {
		email.sendKeys(mail);
	}
	public void password(String password) {
		pwd.sendKeys(password);
	}
	public void login() {
		lgnbtn.click();
	}

}
