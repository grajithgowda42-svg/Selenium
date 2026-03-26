package pageLayers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	private WebDriver driver;
	
	private By userName=By.name("username");
	private By password=By.name("password");
	private By loginBtn=By.xpath("//button[.=' Login ']");
	
	
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	public void userName(String un)
	{
		driver.findElement(userName).sendKeys(un);
	}
	public void password(String pwd)
	{
		driver.findElement(password).sendKeys(pwd);
	}
	public void loginBtn()
	{
		driver.findElement(loginBtn).click();
	}

}
