package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC_login extends BaseClass {
	
	@Test(groups={"Sanity","Master"})
	public  void verifyemail() throws InterruptedException
	{
		logger.info("starting test case");
		
		try
		{
			
		
		//HomePage
		HomePage hp=new HomePage(driver);
		hp.clickMyaccount();
		hp.clicklogin();
		
		//LOgin
		
		LoginPage lp=new LoginPage(driver);
		lp.email(p.getProperty("email"));
		lp.password(p.getProperty("password"));
		lp.login(null);
		
		Thread.sleep(1000);
		
		
		//MyAccount
		MyAccountPage mp =new MyAccountPage(driver);
		boolean targetPage=mp.isMyPageExsists();
		
		Assert.assertTrue(targetPage);
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		
		
		logger.info("Finished login test");
	}
		
		
		/*String displayedmsg=lp.getmsg();
		System.out.println(displayedmsg);
		 if(displayedmsg.equals("My Account"))
		 {
			 System.out.println("right login");
		 }
				
		 else
		 {
			 
			 System.out.println("wrong login");
		 }*/
		
		
	}


