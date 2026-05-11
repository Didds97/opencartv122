
package testCases;

import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC_AccountRegistrationTest  extends BaseClass {
	
	
	
	
	@Test(groups={"Regression","Master"})
	public void verify_account_registration() 
	{
		logger.info("*****Starting TC1***************");
		
		try
		{
		HomePage hp=new HomePage(driver);
		hp.clickMyaccount();
		logger.info("clicked on my account link");
		hp.clickREgister();
		logger.info("clicked on register link");
		
		AccountRegistrationPage regpage =new AccountRegistrationPage(driver);
		
		logger.info("Providing customer details...");
		
		regpage.setfirstname(randomstring().toUpperCase());
		regpage.setlastname(randomstring().toUpperCase());
		regpage.settelephone(randomnum());
		regpage.setemail(randomstring()+"@gmail.com");
		String password=randomalphanumeric();
		System.out.println(password);
		regpage.setPassword(password);
		regpage.setconfirmpassword(password);
		regpage.setPrivacyPolicy();
		regpage.clickcontinue();
		
		
		logger.info("validating msg");
		
	
		
		String confirmmsg=regpage.getconfirmationMessage();
		
		if(confirmmsg.equals("Your Account Has Been Created!"))
		{
			
			Assert.assertTrue(true);
		}
		else
		{
			logger.error("Test failed");
			logger.debug("Debug Logs");
			Assert.assertTrue(false);
			
		}
		
		//Assert.assertEquals(confirmmsg, "Your Account Has Been Created'''!");
		
	}
	catch(Exception e)
	{
	
		Assert.fail();
	}
		logger.info("test case finished");
		
		
	}
	
	
	
	
	

}


