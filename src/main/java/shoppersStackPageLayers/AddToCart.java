package shoppersStackPageLayers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AddToCart {

	private By men = By.xpath("//a[.='Men']");
	private By addToCart = By.xpath("//button[.='add to cart']");
	private By cartIcon = By.id("cartIcon");
	private WebDriver driver;

	public AddToCart(WebDriver driver) {
		this.driver = driver;
	}

	public void clickMen() {
		driver.findElement(men).click();
	}

	public void addCart() {
		driver.findElement(addToCart).click();
	}

	public void clickCart() {
		driver.findElement(cartIcon).click();
	}

}
