package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

	public LoginPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	
	@FindBy(xpath="//input[@id='input-email']")
	WebElement txtemail;
	
	@FindBy(xpath="//input[@id='input-password']")
	WebElement txtPassword;
	
	@FindBy(xpath="//input[@value='Login']")
	WebElement btnLogin;
	
	@FindBy(xpath="//h2[normalize-space()='My Account']")
	WebElement msg;
	
	public void email(String email)
	{
		txtemail.sendKeys(email);
}

	public void password(String password)
	{
		txtPassword.sendKeys(password);
	}
	public void login(String login)
	{
		btnLogin.click();
	}
	
public String getmsg()
{
	
	return(msg.getText());
}
}
