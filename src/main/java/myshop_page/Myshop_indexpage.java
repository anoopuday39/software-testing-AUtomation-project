package myshop_page;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Myshop_indexpage {
	

	    private WebDriver driver;

	    @FindBy(id = "search_query_top") 
	     WebElement searchBar;

	    @FindBy(name = "submit_search") 
	    WebElement searchBtn;

	    @FindBy(xpath = "//b[normalize-space()='Cart']") 
	     WebElement cartIcon;

	    @FindBy(xpath = "//a[@title='Contact us']") 
	    WebElement contactUs;

	    @FindBy(xpath = "//img[@alt='My Shop']") 
	    WebElement logo;

	    @FindBy(xpath = "//strong[normalize-space()='0123-456-789']") 
	     WebElement callNumber;

	    @FindBy(xpath = "//a[@class='bx-next']") 
	   WebElement slideRight;

	    @FindBy(xpath = "//a[@class='bx-prev']") 
	     WebElement slideLeft;

	    @FindBy(xpath = "//button[contains(text(),'Shop now')]") 
	     WebElement shopNow;

	    @FindBy(xpath = "//a[@class='blockbestsellers']") 
	 WebElement bestSeller;

	    @FindBy(id = "newsletter-input")
	   WebElement newsletterEmail;

	    
	    public Myshop_indexpage(WebDriver driver) {
	      
	        PageFactory.initElements(driver, this);
	    }
public WebElement isSearchbarPresent() {
	return searchBar;
	
}
	    
	    public String getPageTitle() {
	        return driver.getTitle();
	    }

	    public boolean isLogoDisplayed() {
	        return logo.isDisplayed();
	    }

	    public void searchFor(String text) {
	        searchBar.sendKeys(text);
	        searchBtn.click();
	    }

	    public void clickCart() {
	        cartIcon.click();
	    }

	    public void clickContactUs() {
	        contactUs.click();
	    }

	    public boolean isContactNumberDisplayed() {
	        return callNumber.isDisplayed();
	    }

	    public void clickShopNow() {
	        shopNow.click();
	    }

	    public void goToBestSeller() {
	        bestSeller.click();
	    }

	    public void subscribeNewsletter(String email) {
	        newsletterEmail.clear();
	        newsletterEmail.sendKeys(email + Keys.ENTER);
	    }
	}
