package pageLayers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class DashBoard {
	private WebDriver driver;
	private By dashBord=By.xpath("//h6");
	private By pim=By.xpath("(//a[@class='oxd-main-menu-item'])[2]");
	private By userDropdown=By.xpath("//p[@class='oxd-userdropdown-name']");
	private By logOutBtn=By.xpath("//a[.='Logout']");
	
	public DashBoard(WebDriver driver)
	{
		this.driver=driver;
	}
	public WebElement getDashboard()
	{
		WebElement dashbrd = driver.findElement(dashBord);
		return dashbrd;
	}
	public void dropdown()
	{
		driver.findElement(userDropdown).click();
	}
	public void logout()
	{
		driver.findElement(logOutBtn).click();
	}
	public void clickPIM()
	{
		driver.findElement(pim).click();
	}
}
