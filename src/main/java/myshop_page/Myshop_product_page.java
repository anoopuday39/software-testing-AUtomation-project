package myshop_page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Myshop_product_page {
	WebDriver driver;
 @FindBy(xpath = "//a[@title='Log in to your customer account']") WebElement sign;
   
	@FindBy(xpath = "//a[@title='Women']") WebElement women;
	@FindBy(xpath = "//*[@id=\"ul_layered_quantity_0\"]/li[2]/label/a") WebElement instock;
	@FindBy(xpath ="//*[@id=\"center_column\"]/ul/li[2]/div/div[2]/h5/a") WebElement products;
	@FindBy(  xpath =  "//*[@id=\"uniform-group_1\"]") WebElement size;
	@FindBy(xpath = "//*[@id=\"color_14\"]") WebElement colourgreen;

	@FindBy(xpath = "//*[@id=\"add_to_cart\"]/button") WebElement addtocart;
	public Myshop_product_page(WebDriver driver) {
		// TODO Auto-generated constructor stub
		PageFactory.initElements(driver, this);
	}
	public void productSelection() {
		Actions actions = new Actions(driver);
		women.click();
		instock.click();
		
		actions.moveToElement(products).perform();
		products.click();
		
	}
	public void selectsize() {
		
		Select select = new Select(size);
		select.selectByValue("2");
		colourgreen.click();
		addtocart.click();
		
		
		System.out.println("product details:" + products.getText());
	}
	}
		
	


	
		
		
	


