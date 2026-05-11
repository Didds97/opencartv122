package testCases;



import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;




public class TC_LoginDDT extends BaseClass{
	
	
	@Test(dataProvider="LoginData",dataProviderClass = DataProviders.class, groups="DataDriven")  //getting data provider from different class
	public void verify_loginDDT(String email,String pwd,String exp) throws InterruptedException
	{
		logger.info("starting test case");
		//HomePage
				HomePage hp=new HomePage(driver);
				hp.clickMyaccount();
				hp.clicklogin();
				
				//LOgin
				
				LoginPage lp=new LoginPage(driver);
				lp.email(email);
				lp.password(pwd);
				lp.login(null);
				
				Thread.sleep(1000);
				
				
				//MyAccount
				MyAccountPage mp =new MyAccountPage(driver);
				boolean targetPage=mp.isMyPageExsists();
				
				
/*Data is valid -login success- test pass- logout
				 login failed-test fail

Data is invalid-login success-test fail-logout
			    login failed-test pass*/
		
if(exp.equalsIgnoreCase("Valid"))	
			
{
	if(targetPage==true)
	{
		mp.clicklogoiut();
		Assert.assertTrue(true);
		
	}
	
	else
	{ 
		Assert.assertTrue(false);
	}
}

if(exp.equalsIgnoreCase("Invalid"))
				
				if(targetPage==true)
				{
					mp.clicklogoiut();
					Assert.assertTrue(false);
					
				}
				
				else
				{
					Assert.assertTrue(true);
				}
		
logger.info("fished test case");
	}
	
	


}
