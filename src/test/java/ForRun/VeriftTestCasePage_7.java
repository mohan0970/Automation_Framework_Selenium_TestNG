package ForRun;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import Base.Base;
import utils.CommonActions;

public class VeriftTestCasePage_7 extends Base{

	@Test()
	public void verifyTestCasePage()
	{
		navigateToUrl();
		CommonActions actions = new CommonActions(driver);
		actions.verifyHomePageVisible();
		driver.findElement(By.linkText("Test Cases")).click();
		boolean verifyTestCasePage = driver.findElement(By.xpath("//b[text()='Test Cases']")).isDisplayed();
		assertTrue(verifyTestCasePage, "Test case page is not visible");
	}
}
