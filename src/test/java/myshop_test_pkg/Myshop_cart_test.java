package myshop_test_pkg;

import org.testng.annotations.Test;

import myshop_basepkg.myshop_baseclass;
import myshop_page.Myshop_cart_page;
import myshop_page.Myshop_login;

public class Myshop_cart_test extends myshop_baseclass {
Myshop_login lp;


@Test
public void loginSetup() {
	lp= new Myshop_login(driver);
	lp.singinClick();
	lp.loginDetails("anoopuday3667@gmail.com", "anoopuday322");
	lp.clickLogin();
}
	@Test
	public void testCart() {
		Myshop_cart_page h = new Myshop_cart_page(driver);
		h.cartVerification();
	}

}
