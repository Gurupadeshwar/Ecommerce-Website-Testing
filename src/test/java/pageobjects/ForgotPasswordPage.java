package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ForgotPasswordPage extends BasePage{

	public ForgotPasswordPage(WebDriver driver) {
		super(driver);
	
	}
	@FindBy(xpath="//input[@formcontrolname='userEmail']")
	WebElement mail;
	
	@FindBy(xpath="//input[@id='userPassword']")
	WebElement pwd;
	@FindBy(xpath="//input[@id='confirmPassword']")
	WebElement cnfpwd;
	
	@FindBy(xpath="//button[normalize-space()='Save New Password']")
	WebElement savebtn;
	
	@FindBy(xpath="//a[normalize-space()='Login']")
	WebElement loginbtn;
	
	@FindBy(xpath="//a[normalize-space()='Register']")
	WebElement regbtn;
	
	public void registeredmail(String email) {
		mail.sendKeys(email);
	}
	public void password(String pass) {
		pwd.sendKeys(pass);
	}
	public void confirmpassword(String cnfpass) {
		cnfpwd.sendKeys(cnfpass);
	}
	public void save() {
		savebtn.click();
	}
	public void loginlink() {
		loginbtn.click();
	}
	public void registerlink() {
		regbtn.click();
	}
}
