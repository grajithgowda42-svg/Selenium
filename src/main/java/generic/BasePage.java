package generic;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import pageLayers.AddEmp;
import pageLayers.DashBoard;
import pageLayers.LoginPage;

public class BasePage {

	public WebDriver driver;
	public DashBoard dp;
	public  LoginPage lp;
	public AddEmp emp;
	
	@BeforeMethod
	
	public void setUp()
	{
		 driver = new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(8));
		 lp=new LoginPage(driver);
		 dp=new DashBoard(driver);
		 emp=new AddEmp(driver);
		 
		 
		 lp.userName("Admin");
		 lp.password("admin123");
		 lp.loginBtn();
	}
	@AfterMethod
	public void tearDown() throws InterruptedException 
	{
		dp.dropdown();
		Thread.sleep(2000);
		dp.logout();
		Thread.sleep(2000);
		driver.quit();
	}
}
