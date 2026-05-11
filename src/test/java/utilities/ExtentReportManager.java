package utilities;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.activation.DataSource;

import org.apache.commons.mail.DataSourceResolver;
import org.apache.commons.mail.DefaultAuthenticator;
import org.apache.commons.mail.ImageHtmlEmail;
import org.apache.commons.mail.resolver.DataSourceUrlResolver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import testBase.BaseClass;

public class ExtentReportManager implements ITestListener {
	public ExtentSparkReporter sparkReporter;
	public ExtentReports extent;
	public ExtentTest test;
	
	String repName;
	
	public void onStart(ITestContext testContext)
	{
		/*SimpleDateFormat df=new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss");
		Date dt=new Date();
		String currentdatetimestamp=df.format(dt);*/
		
		String timeStamp=new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
		repName = "Test-Report-"+timeStamp+".html";
		sparkReporter =new ExtentSparkReporter (".\\reports\\"+repName);
		
		sparkReporter.config().setDocumentTitle("Opencart Automation Report");
		sparkReporter.config().setReportName("Opencart Functional Testing");
		sparkReporter.config().setTheme(Theme.DARK);
		
		extent = new ExtentReports();
		extent.attachReporter(sparkReporter);
		extent.setSystemInfo("Application", "opencart");
		extent.setSystemInfo("Module", "Admin");
		extent.setSystemInfo("Sub Module", "Customers");
		extent.setSystemInfo("User Name", System.getProperty("user.name"));
		extent.setSystemInfo("Environment", "QA");
		
		
		
		String os =testContext.getCurrentXmlTest().getParameter("os");
		extent.setSystemInfo("Operating Sysem", os);
		
		String browser=testContext.getCurrentXmlTest().getParameter("browser");
		extent.setSystemInfo("Browser", browser);
		
		List<String> includedGroups =testContext.getCurrentXmlTest().getIncludedGroups();
		if(!includedGroups.isEmpty()) {
			extent.setSystemInfo("Groups", includedGroups.toString());
			
			
		}
		
	}
	
	public void onTestSuccess(ITestResult result) {
		
		test=extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.PASS, result.getName()+"got successfully executed");
		
		
	}
	
	/*public void onTestFailure(ITestResult result) {
		
		
		
		test=extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		
		test.log(Status.FAIL, result.getName()+"got failed");
		test.log(Status.INFO, result.getThrowable().getMessage());
		
		try {
			String imgPath = new BaseClass().captureScreen(result.getName());
			if(imgPath  !=null) {
				test.addScreenCaptureFromPath(imgPath);
				
			}
					
			
			
		}
		catch(IOException e)
		{
			e.printStackTrace();
			
		}
		
		
	}*/
	public void onTestFailure(ITestResult result) {
	    
	    test = extent.createTest(result.getTestClass().getName());
	    test.assignCategory(result.getMethod().getGroups());
	    
	    test.log(Status.FAIL, result.getName() + "got failed");
	    
	    if (result.getThrowable() != null) {
	        test.log(Status.INFO, result.getThrowable().getMessage());
	    }

	    // Screenshot logic - No try-catch needed if captureScreen throws RuntimeException
	    try {
	        String imgPath = new BaseClass().captureScreen(result.getName());
	        
	        if (imgPath != null && !imgPath.isEmpty()) {
	            test.addScreenCaptureFromPath(imgPath);
	            
	            
	        }
	    } 
	    catch (Exception e) {     // Changed to Exception (broad catch)
	        e.printStackTrace();
	        test.log(Status.WARNING, "Could not attach screenshot: " + e.getMessage());
	    }
	}
public void onTestSkipped(ITestResult result) {
	
	test=extent.createTest(result.getTestClass().getName());
	test.assignCategory(result.getMethod().getGroups());
	
	test.log(Status.SKIP, result.getName()+"got skipped");
	test.log(Status.INFO, result.getThrowable().getMessage());

	
	

}

public void onFinish(ITestContext testContext)
{
	extent.flush();
	
	String pathofExtentReport =System.getProperty("user.dir")+"\\reports\\"+repName;
	File extentReport = new File(pathofExtentReport);
	
	try {
		Desktop.getDesktop().browse(extentReport.toURI());
	}
	catch(IOException e) {
		e.printStackTrace();
	}
	/*
	try {
		URL url = new URL("file:///"+System.getProperty("user.dir")+"\\reports\\"+repName);
		
		
		ImageHtmlEmail email =new ImageHtmlEmail();
		email.setDataSourceResolver(new DataSourceUrlResolver(url));
		email.setHostName("smtp.googleemail.com");
		email.setSmtpPort(465);
		email.setAuthenticator(new DefaultAuthenticator("dd@gmail.com", "password"));
		email.setSSLOnConnect(true);
		email.setFrom("dd@gmail.com");
		email.setSubject("TestREsult");
		email.setMsg("Please find attached report");
		email.addTo("deepakdd9999@gmail.com");
		email.attach(url,"extent report","please cehck report");
		email.send();
	}
	catch(Exception e)
	{
		e.printStackTrace();
	}
	*/
	
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	}
	
	
	

