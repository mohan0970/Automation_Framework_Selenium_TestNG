package ForRun;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import Base.Base;
import utils.CommonActions;

public class VerifyProductQuantityInCart_13 extends Base{

	@Test()
	public void verifyProductQuantityInCart()
	{
		navigateToUrl();
		CommonActions actions = new CommonActions(driver);
		actions.verifyHomePageVisible();
		actions.viewProduct();
		actions.verifyProductdetailPage();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		WebElement quantity = wait.until(
		        ExpectedConditions.visibilityOfElementLocated(By.id("quantity")));
		quantity.clear();
		quantity.sendKeys("4");
		actions.addToCart();
		driver.findElement(By.xpath("//u[contains(text(),'View Cart')]")).click();
		WebElement noOfQuantity =  driver.findElement(By.xpath("//td[@class='cart_quantity']/button"));
		assertEquals(noOfQuantity.getText(),"4", "Quantity value is mismatch");
		System.out.println(noOfQuantity.getText());
		
	}
}
