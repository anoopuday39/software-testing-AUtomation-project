package myshop_test_pkg;

import org.testng.annotations.Test;

import myshop_basepkg.myshop_baseclass;
import myshop_page.Myshop_login;
import myshop_page.Myshop_product_page;

public class Myshop_producttest extends myshop_baseclass {
	Myshop_login lp;
	
@Test
public void loginSetup() {
	
		lp= new Myshop_login(driver);
		lp.singinClick();
		lp.loginDetails("anoopuday3667@gmail.com", "anoopuday322");
		lp.clickLogin();
}
@Test
public void productSelection() {
	Myshop_product_page	pg= new Myshop_product_page(driver);
	pg.productSelection();
}
@Test
public void selectAttribute() {
	Myshop_product_page n = new Myshop_product_page(driver);
	n.selectsize();
}



	
	
	
	
}


