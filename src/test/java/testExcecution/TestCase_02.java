package testExcecution;


import org.testng.Assert;
import org.testng.annotations.Test;

import generic.BasePage;

public class TestCase_02 extends BasePage{
	@Test
	public void ademp()
	{
		dp.clickPIM();
		String ar = emp.verifyPim();
		String er= "PIM";
		Assert.assertEquals(ar, er);
		System.out.println("TC_02 is Passed");
		emp.addEmploy();
		emp.fname("Admin");
		emp.lastname("Kumar");
		emp.clickSave();
		
	}
	


}
