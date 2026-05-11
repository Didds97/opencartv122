package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage {

	public AccountRegistrationPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy(xpath="//input[@id='input-firstname']")
	WebElement txtfirstname;
	
	@FindBy(xpath="//input[@id='input-lastname']")
	WebElement txtlastname;
	
	@FindBy(xpath="//input[@id='input-email']")
	WebElement txtemail;
	
	@FindBy(xpath="//input[@id='input-telephone']")
	WebElement txttelephone;
	
	@FindBy(xpath="//input[@id='input-password']")
	WebElement txtpassword;
	
	@FindBy(xpath="//input[@id='input-confirm']")
	WebElement txtconfirmpass;
	
	@FindBy(xpath="//input[@name='agree']")
	WebElement chkdpolicy;
	
	@FindBy(xpath="//input[@value='Continue']")
	WebElement submit;
	
	@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement msgconfirmation;

	public void setfirstname(String fname) {
		txtfirstname.sendKeys(fname);
		
		
	}
	
	public void setlastname(String lname) {
		txtlastname.sendKeys(lname);
		
		
	}
	
	
	public void setemail(String email) {
		txtemail.sendKeys(email);
		
		
	}
	
	
	public void settelephone(String tel) {
		txttelephone.sendKeys(tel);
		
		
	}
	
	
	public void setPassword(String pwd) {
		txtpassword.sendKeys(pwd);
		
		
	}
	
	public void setconfirmpassword(String pwd) {
		txtconfirmpass.sendKeys(pwd);
		
		
		
	}
	
	public void setPrivacyPolicy() {
		chkdpolicy.click();;
		
		
	}
	
	public void clickcontinue() {
		submit.click();
		
		
	}
	
	public String getconfirmationMessage() {
		try {
			return(msgconfirmation.getText());
		}
		catch(Exception e) {
			return (e.getMessage());
		}
		
		
	}
	
	
	

}
