package myshop_page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Myshop_cart_page {
@FindBy(xpath = "//a[@title='View my shopping cart']") WebElement cart;
@FindBy(xpath ="//a[@class='button btn btn-default standard-checkout button-medium']//span[contains(text(),'Proceed to checkout')]")
WebElement checkout;
@FindBy(xpath = "//button[@name='processAddress']//span[contains(text(),'Proceed to checkout')]")
WebElement checkout2;
@FindBy(xpath = "//input[@id='cgv']")WebElement checkbox;
@FindBy(xpath = "//button[@name='processCarrier']//span[contains(text(),'Proceed to checkout')]")
WebElement proceedcheckout3;
@FindBy(xpath = "//a[@title='Pay by check.']")
WebElement paybycheck;
@FindBy(xpath = "//span[normalize-space()='I confirm my order']") WebElement confrmorder;
@FindBy(xpath = "//p[@class='alert alert-success']") WebElement orderconfrm_msg;

public Myshop_cart_page(WebDriver driver) {
	// TODO Auto-generated constructor stub
	PageFactory.initElements(driver, this);
}

public void cartVerification() {
	cart.click();
	checkout.click();
	checkout2.click();
	checkbox.click();
	proceedcheckout3.click();
	paybycheck.click();
	confrmorder.click();
	orderconfrm_msg.getText();
}
}
