package ForRun;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.Base;
import utils.CommonActions;
public class VerifyScrollUpByUsingArrow_25 extends Base{

	@Test()
	public void verifyScrollUpByUsingArrow()
	{
		navigateToUrl();
		CommonActions actions = new CommonActions(driver);
		actions.skipAds();
		actions.verifyHomePageVisible();
		actions.scrollToFooter();
		actions.verifySubscriptionText();
		driver.findElement(By.id("scrollUp")).click();
		handleGoogleVignette();
		driver.findElement(By.id("scrollUp")).click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement text = wait.until(
		ExpectedConditions.visibilityOfElementLocated(
		By.xpath("//div[contains(@class,'item active')]//h2[contains(text(),'Full-Fledged practice website')]")));
		Assert.assertTrue(text.isDisplayed(), "Text is not diplayed");
	}
}
