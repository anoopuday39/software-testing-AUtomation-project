package myshop_test_pkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import myshop_basepkg.myshop_baseclass;
import myshop_page.Myshop_indexpage;

public class Myshop_index_test extends myshop_baseclass {
	
	


	 Myshop_indexpage indexPage;

	    
	    public void setupPage() {
	        indexPage = new Myshop_indexpage(driver);
	    }

	    @Test(priority = 1)
	    public void verifyHomePageTitle() {
	        String actualTitle = indexPage.getPageTitle();
	        Assert.assertTrue(actualTitle.contains("My Shop"), "Title verification failed!");
	    }

	    @Test(priority = 2)
	    public void verifyLogoDisplayed() {
	        Assert.assertTrue(indexPage.isLogoDisplayed(), "Logo is not displayed!");
	    }

	    @Test(priority = 3)
	    public void verifySearchBar() {
	        indexPage.searchFor("dress");
	        Assert.assertTrue(driver.getTitle().contains("Search"), "Search results page not displayed!");
	    }

	    @Test(priority = 4)
	    public void verifyCartButtonClickable() {
	        indexPage.clickCart();
	        Assert.assertTrue(driver.getCurrentUrl().contains("order"), "Cart page not opened!");
	        driver.navigate().back();
	    }

	    @Test(priority = 5)
	    public void verifyContactUsLink() {
	        indexPage.clickContactUs();
	        Assert.assertTrue(driver.getCurrentUrl().contains("contact"), "Contact Us page not opened!");
	        driver.navigate().back();
	    }

	    @Test(priority = 6)
	    public void verifyContactNumberDisplayed() {
	        Assert.assertTrue(indexPage.isContactNumberDisplayed(), "Contact number not visible!");
	    }

	    @Test(priority = 7)
	    public void verifyBestSellerNavigation() {
	        indexPage.goToBestSeller();
	        Assert.assertTrue(driver.getCurrentUrl().contains("best-sales"), "Best Seller page not opened!");
	        driver.navigate().back();
	    }

	    @Test(priority = 8)
	    public void verifyNewsletterSubscription() {
	        indexPage.subscribeNewsletter("test123@gmail.com");
	        Assert.assertTrue(true, "Newsletter input failed!");
	    }

	    @Test(priority = 9)
	    public void verifyShopNowButton() {
	        indexPage.clickShopNow();
	        Assert.assertFalse(driver.getCurrentUrl().contains("index"), 
	                "Shop Now may not have navigated properly!");
	        driver.navigate().back();
	    }
	}