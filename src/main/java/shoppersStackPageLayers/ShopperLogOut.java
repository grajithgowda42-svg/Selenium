package shoppersStackPageLayers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ShopperLogOut {

	private By profile=By.xpath("//div[.='u']");
	private By logOut=By.xpath("//li[.='Logout']");
	private WebDriver driver;
	
	
	public ShopperLogOut(WebDriver driver)
	{
		this.driver=driver;
	}
	
	public void clickProfile()
	{
		driver.findElement(profile).click();
	}
	public void clickLogout()
	{
		driver.findElement(logOut).click();
	}

}
