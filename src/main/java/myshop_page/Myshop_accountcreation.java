package myshop_page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Myshop_accountcreation {


@FindBy(xpath ="//a[@title='Log in to your customer account']") WebElement signinButton;
@FindBy(xpath = "//input[@id='email_create']") WebElement emailEnter;
@FindBy(xpath = "//span[normalize-space()='Create an account']") WebElement createacct_btn ;
@FindBy(xpath = "//input[@id='id_gender1']") WebElement Mr;
@FindBy(xpath = "//input[@id='customer_firstname']")WebElement firstname;
@FindBy(xpath = "//input[@id='customer_lastname']")WebElement lastname;

@FindBy(xpath = "//input[@id='passwd']")WebElement password;
@FindBy(xpath = "//select[@id='days']")WebElement day;
@FindBy(xpath = "//select[@id='months']")WebElement month;
@FindBy(xpath = "//select[@id='years']") WebElement year;
@FindBy(xpath = "//input[@id='newsletter']") WebElement singinCheckbox;
@FindBy(xpath = "//input[@id='optin']") WebElement offersCheckbox;
@FindBy(xpath = "//span[normalize-space()='Register']") WebElement register_button;
@FindBy(xpath = "//*[@id=\"center_column\"]/p[1]") WebElement sucess_msg;



public Myshop_accountcreation(WebDriver driver) {
	// TODO Auto-generated constructor stub
	PageFactory.initElements(driver, this);
}
public void click_Signin() {
	signinButton.click();
}
public void enter_Email(String email) {
	emailEnter.sendKeys(email);
	
	
}
public void createAcount() {
	createacct_btn.click();
}

public void honorificSelection(String fname,String lname,String pwd) {
	Mr.click();
	firstname.sendKeys(fname);
	lastname.sendKeys(lname);
	password.sendKeys(pwd);

	Select select = new Select(day);
	select.selectByValue("2");		

	Select m= new Select(month);
	m.selectByValue("2");

	Select y= new Select(year);
	y.selectByValue("1991");
}
public void signinCheckbox() {
	singinCheckbox.click();
}
public void offersCheckbox() {
	offersCheckbox.click();
}
public void registerButton() {
	register_button.click();
	
}
public String getConformatioMsg() {
	return (sucess_msg.getText());
}
	
}


