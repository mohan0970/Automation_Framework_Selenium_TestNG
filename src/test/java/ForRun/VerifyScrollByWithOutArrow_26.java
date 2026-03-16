package ForRun;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.Base;
import utils.CommonActions;
public class VerifyScrollByWithOutArrow_26 extends Base{

	@Test()
	public void verifyScrollWithOutArrow()
	{
		navigateToUrl();
		CommonActions actions = new CommonActions(driver);
		actions.skipAds();
		actions.verifyHomePageVisible();
		actions.scrollToFooter();
		actions.verifySubscriptionText();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0,0);");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement text = wait.until(
		ExpectedConditions.visibilityOfElementLocated(
		By.xpath("//div[contains(@class,'item active')]//h2[contains(text(),'Full-Fledged practice website')]")));
		Assert.assertTrue(text.isDisplayed(), "Text is not diplayed");
	}
}
