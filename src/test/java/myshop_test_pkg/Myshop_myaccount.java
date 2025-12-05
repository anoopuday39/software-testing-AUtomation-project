package myshop_test_pkg;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import myshop_basepkg.myshop_baseclass;
import myshop_excelutil_pkg.Myshop_util_class;
import myshop_page.Myshop_accountcreation;


public class Myshop_myaccount extends myshop_baseclass {
	@Test
	
	
	public void myaccountValues() throws InterruptedException, IOException {
		test=extent.createTest("registration validation");
	
		
		Myshop_accountcreation ac= new Myshop_accountcreation(driver);
		
		String xl="C:\\Users\\udaya\\Downloads\\myshop_account_creation.xlsx";
		String sheet="Sheet1";
		
		ac.click_Signin();
		ac.enter_Email("an00puday46669@gmail.com");
		ac.createAcount();
		
		int rowCount = Myshop_util_class.getRowCount(xl, sheet); 
		System.out.println(rowCount);
		for (int i = 1; i <= rowCount; i++) {
			String fname=Myshop_util_class.getCellvalue(xl, sheet, i, 0);
			String lname=Myshop_util_class.getCellvalue(xl, sheet, i, 1);
			String pwd=Myshop_util_class.getCellvalue(xl, sheet, i, 2);
			System.out.println("firstname:"+fname +",lastname:"+lname +",password:"+pwd);
			
		
		ac.honorificSelection(fname,lname,pwd);
		ac.signinCheckbox();
		ac.offersCheckbox();
		ac.registerButton();
	String confrmsg=	ac.getConformatioMsg();
	Assert.assertEquals(confrmsg, "Your account has been created.");
		Thread.sleep(2000);
		String currenturl=driver.getCurrentUrl();
		if(currenturl.equalsIgnoreCase("http://www.automationpractice.pl/index.php?controller=my-account")) {
		if(confrmsg.equalsIgnoreCase("Your account has been created.")){
		System.out.println("registration passed");
		test.log(Status.PASS, "Login successful for user: " + fname);
		}
		else {
			System.out.println("registration failed");
			test.log(Status.FAIL, "user registration failed");
			
			String screenshotPath = screenshotMethod(driver, "registration fail_");
			test.addScreenCaptureFromPath(screenshotPath);
		}
		Thread.sleep(1000);
		}}}}
		
	
		
	


