package myshop_page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Myshop_login {
	
	WebDriver driver;
	
	@FindBy(xpath ="//a[@title='Log in to your customer account']") WebElement signin;
	@FindBy(xpath ="//input[@id='email']") WebElement emailadd;
	@FindBy(xpath ="//input[@id='passwd']") WebElement passwd;
	@FindBy(xpath = "//span[normalize-space()='Sign in']") WebElement login;
	@FindBy(xpath = "//a[@title='Log me out']") WebElement signout;
	@FindBy(xpath = "//*[@id=\"center_column\"]/div[1]") WebElement error_msg;
	
	public Myshop_login(WebDriver driver) {
		// TODO Auto-generated constructor stub
		PageFactory.initElements(driver, this);
	}
	public void singinClick() {
		signin.click();
	}
	public void loginDetails(String email,String pwd) {
		emailadd.sendKeys(email);
		passwd.sendKeys(pwd);
	}
	public void clickLogin() {
		login.click();
	}
	public void singOut() {
		signout.click();
	}
	
	
	public WebElement error_msg() {
		// TODO Auto-generated method stub
		return error_msg;
	}
	
	}


