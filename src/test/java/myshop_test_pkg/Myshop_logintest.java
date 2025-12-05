package myshop_test_pkg;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import myshop_basepkg.myshop_baseclass;
import myshop_excelutil_pkg.Myshop_util_class;
import myshop_page.Myshop_login;



public class Myshop_logintest extends myshop_baseclass {
	
	@Test
	public void verifyLogin() throws InterruptedException, IOException {
		test=extent.createTest("login validation");
		Myshop_login p1 = new Myshop_login(driver);
		
		String xl = "C:\\Users\\udaya\\Downloads\\loginpage (2).xlsx";
		String Sheet = "Sheet1";
		
		int rowCount =Myshop_util_class.getRowCount(xl, Sheet); 
		System.out.println(rowCount);
		for (int i = 1; i<=rowCount;i++) {
			Thread.sleep(2000);
			p1.singinClick();
			Thread.sleep(2000);
			int cellCount = Myshop_util_class.getcellCount(xl, Sheet, i); 
			System.out.println("Cell Count = " + cellCount);
				String userName =Myshop_util_class.getCellvalue(xl, Sheet, i, 0);	
				String pwd = Myshop_util_class.getCellvalue(xl, Sheet, i, 1);			
				String exp=Myshop_util_class.getCellvalue(xl, Sheet, i, 2);
				System.out.println("username:"+userName +",pasword:"+pwd+ ",expected:" +exp);
				p1.loginDetails(userName, pwd);
				Thread.sleep(2000);
				p1.clickLogin();
				p1.error_msg();
				Thread.sleep(2000);
				driver.navigate().refresh();
				
				
				
				
				
				String currentUrl = driver.getCurrentUrl();

				if (currentUrl.equals("http://www.automationpractice.pl/index.php?controller=my-account")) {
					if (exp.equalsIgnoreCase("pass")) {
						System.out.println("Login Passed");
						test.log(Status.PASS, "Login successful for user: " + userName);
						Thread.sleep(1000);
					
					} else {
						System.out.println("Login should have failed but passed");
						test.log(Status.FAIL, "Unexpected pass for user: " + userName);
						String screenshotPath = screenshotMethod(driver, "login_fail_" + userName);
						test.addScreenCaptureFromPath(screenshotPath);
					}
					Thread.sleep(1000);
					driver.get(url);

				} else {
					WebElement msg = p1.error_msg();
					if (msg.isDisplayed() && exp.equalsIgnoreCase("fail")) {
						System.out.println("Login failed as expected");
						test.log(Status.PASS, "Login failed correctly for user: " + userName);
					} else {
						System.out.println("Login failed unexpectedly");
						test.log(Status.FAIL, "Unexpected failure for user: " + userName);
						String screenshotPath = screenshotMethod(driver, "login_fail_" + userName);
						test.addScreenCaptureFromPath(screenshotPath);
					}
					//p1.singOut();
					driver.get(url);
					
					
				}
			}
		}
			
	}
	