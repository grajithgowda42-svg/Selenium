package testExcecution;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import generic.BasePage;

public class TestCase_01 extends BasePage {
	@Test
	public void testcase01()
	{
		
		WebElement element = dp.getDashboard();
		String ar = element.getText();
		String er="Dashboard";
		Assert.assertEquals(ar, er);
		System.out.println("TC_01 Passed");
	}
	
	
}
