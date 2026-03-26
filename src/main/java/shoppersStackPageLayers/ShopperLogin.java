package shoppersStackPageLayers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ShopperLogin {
	
	private By loginbtn1=By.xpath("//button[.='Login']");
	private By email=By.id("Email");
	private By password=By.id("Password");
	private By loginbtn2=By.xpath("//span[.='Login']");
	private WebDriver driver;
	
	public ShopperLogin(WebDriver driver)
	{
		this.driver=driver;
	}
	
	public void login1()
	{
		driver.findElement(loginbtn1).click();
	}
	public void enterEmail(String emailid)
	{
		driver.findElement(email).sendKeys(emailid);
	}
	public void enterPassword(String pwd)
	{
		driver.findElement(password).sendKeys(pwd);
	}
	public void clickLoginBtn2()
	{
		driver.findElement(loginbtn2).click();
	}

}
