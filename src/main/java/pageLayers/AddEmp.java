package pageLayers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class AddEmp {
	private By addEmp=By.xpath("//a[.='Add Employee']");
	private By fName=By.name("firstName");
	private By lastName=By.name("lastName");	
	private By saveBth=By.xpath("//button[.=' Save ']");
	private By PIMVerify=By.xpath("//h6");
	private WebDriver driver;
	
	public AddEmp(WebDriver driver)
	{
		this.driver=driver;
	}
	
	public void addEmploy()
	{
		driver.findElement(addEmp).click();
	}
	public void fname(String firstname)
	{
		driver.findElement(fName).sendKeys(firstname);
	}
	public void lastname(String lstname)
	{
		driver.findElement(lastName).sendKeys(lstname);
	}
	public void clickSave()
	{
		driver.findElement(saveBth).click();
	}
	public String verifyPim()
	{
		WebElement pimV = driver.findElement(PIMVerify);
		String VPIM = pimV.getText();
		return VPIM;
	}

}
