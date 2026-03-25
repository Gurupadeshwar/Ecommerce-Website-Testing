package pageobjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RegisterPage extends BasePage{
	public RegisterPage(WebDriver driver) {
		super(driver);
	}
	@FindBy(xpath="//a[normalize-space()='Register']")
	WebElement registerbtn;
	@FindBy(xpath="//input[@id='firstName']")
	WebElement fstname;
	
	@FindBy(xpath="//input[@id='lastName']")
	WebElement lstname;
	
	@FindBy(xpath="//input[@id='userEmail']")
	WebElement email;
	
	@FindBy(xpath="//input[@id='userMobile']")
	WebElement phnno;
	
	@FindBy(xpath="//select[@formcontrolname='occupation']")
	WebElement dropOccu;
	
	@FindBy(xpath="//input[@value='Male']")
	WebElement male;
	
	@FindBy(xpath="//input[@value='Female']")
	WebElement female;
	
	@FindBy(xpath="//input[@id='userPassword']")
	WebElement pwd;
	
	@FindBy(xpath="//input[@id='confirmPassword']")
	WebElement cnfpwd;
	
	@FindBy(xpath="//input[@type='checkbox']")
	WebElement chkbx;
	
	@FindBy(xpath="//input[@id='login']")
	WebElement regbtn;
	
	@FindBy(xpath="//p[@class='login-wrapper-footer-text']")
	WebElement alrdyhvacc;
	
	@FindBy(xpath="//h1[normalize-space()='Account Created Successfully']")
	WebElement success;
	
	public void registerbtn() {
		registerbtn.click();
	}
	
	public void firstname(String fname) {
		fstname.sendKeys(fname);
	}
	
	public void lastname(String lname) {
		lstname.sendKeys(lname);
	}
	public void email(String mail) {
		email.sendKeys(mail);
	}
	public void phoneno(String phno) {
		phnno.sendKeys(phno);
	}
	public void dropoccupation(String occuvalue) {
		dropOccu.click();
		Select select=new Select(dropOccu);
		select.selectByVisibleText(occuvalue);
	}
	public void maleradio() {
		male.click();
	}
	public void femaleradio() {
		female.click();
	}
	public void password(String pswd) {
		pwd.sendKeys(pswd);
	}
	public void cnfpassword(String cnfpswd) {
		cnfpwd.sendKeys(cnfpswd);
	}
	public void chkbox() {
		chkbx.click();
	}
	public void register() {
		regbtn.click();
	}
	public void alreadyregis() {
		alrdyhvacc.click();
	}
	public boolean isAccountCreated() {
	    try {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.visibilityOf(success));
	        return true;
	    } catch (Exception e) {
	        return false;
	    }
	}
	
	
}
