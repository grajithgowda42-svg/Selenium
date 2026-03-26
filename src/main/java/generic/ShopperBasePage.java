package generic;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import shoppersStackPageLayers.AddToCart;
import shoppersStackPageLayers.BuyOnCOD;
import shoppersStackPageLayers.ShopperLogOut;
import shoppersStackPageLayers.ShopperLogin;

public class ShopperBasePage {
	public WebDriver driver;
	public ShopperLogin login;
	public ShopperLogOut logout;
	public AddToCart addTocart;
	public BuyOnCOD buyOnCOD;

	@BeforeMethod
	public void login() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://www.shoppersstack.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(8));
		driver.manage().window().maximize();

		login = new ShopperLogin(driver);
		addTocart = new AddToCart(driver);
		buyOnCOD = new BuyOnCOD(driver);

		Thread.sleep(2000);
		login.login1();
		login.enterEmail("goldenshade14@gmail.com");
		login.enterPassword("User@121");
		login.clickLoginBtn2();

	}

	@AfterMethod
	public void logOut() throws InterruptedException {
		logout = new ShopperLogOut(driver);
		logout.clickProfile();
		logout.clickLogout();
		Thread.sleep(2000);
		driver.quit();

	}

}
