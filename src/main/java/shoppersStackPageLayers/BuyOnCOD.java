package shoppersStackPageLayers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BuyOnCOD {

	private By buyNowbtn=By.xpath("//*[name()='svg' and @data-testid='BoltIcon']");
	private By address=By.name("address");
	private By AddresprcdBtn=By.xpath("//button[.='Proceed']");
	private By cod=By.xpath("//input[@value='COD']");
	private By payProceedBtn=By.xpath("//button[.='Proceed']");
	private WebDriver driver;
	
	public BuyOnCOD(WebDriver driver)
	{
		this.driver=driver;
	}
	

}
