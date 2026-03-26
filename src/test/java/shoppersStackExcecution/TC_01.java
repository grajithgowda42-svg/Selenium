package shoppersStackExcecution;

import org.testng.annotations.Test;

import generic.ShopperBasePage;

public class TC_01 extends ShopperBasePage{
	@Test
	public void addtoCart()
	{
		addTocart.clickMen();
		addTocart.addCart();
		addTocart.clickCart();
		System.out.println(driver.getTitle());
	}

}
