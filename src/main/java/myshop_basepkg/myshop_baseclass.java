package myshop_basepkg;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class myshop_baseclass {
	public static WebDriver driver;
	public String url="http://www.automationpractice.pl/index.php";
	public static ExtentSparkReporter reporter;
	public static ExtentReports extent;
	public static ExtentTest test;
	
	@BeforeTest
	public void SetupBrowser() {
		String reportpath=".\\Reports\\swag_.html";
		reporter=new ExtentSparkReporter(reportpath);
		reporter.config().setDocumentTitle("Automation report");
		reporter.config().setReportName("Functional test");
		reporter.config().setTheme(Theme.DARK);

		extent=new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("hostname","localhost");
		extent.setSystemInfo("os", "Window11");
		extent.setSystemInfo("Tester name", "Anoop U");
		extent.setSystemInfo("Browser name","Chrome");
		driver=new ChromeDriver();
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get(url);
	}

@AfterMethod
public void testResults(ITestResult result) throws IOException  {
	if(result.getStatus()==ITestResult.FAILURE) {
		test.log(Status.FAIL,"test case failed is "+ result.getName());
		test.log(Status.FAIL,"test case failed is "+result.getThrowable());

		String screenshotpath=screenshotMethod(driver,result.getName());
		test.addScreenCaptureFromPath(screenshotpath);
	}
	else if (result.getStatus()==ITestResult.SKIP) {
		test.log(Status.SKIP,"test case skipped is "+result.getName());
	}
	else if(result.getStatus()==ITestResult.SUCCESS) {
		test.log(Status.PASS,"test case passed is "+result.getName());
	}
}
public static String screenshotMethod(WebDriver driver, String screenshotname) throws IOException {
	File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	String destination=".//Reports//screenshot//"+screenshotname+".png";
	File dest=new File(destination);
	FileHandler.copy(src, dest);
	return dest.getAbsolutePath();
	
	
}
@AfterTest
public void teardown() {
	extent.flush();
}



}