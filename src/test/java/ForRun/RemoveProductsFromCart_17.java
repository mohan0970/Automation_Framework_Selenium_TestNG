package ForRun;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.Base;
import utils.CommonActions;

public class RemoveProductsFromCart_17 extends Base{

	@Test()
	public void removeProductFromCart() throws InterruptedException
	{
		navigateToUrl();
		CommonActions actions = new CommonActions(driver);
		actions.verifyHomePageVisible();
		actions.addToCartFirstProduct();
		actions.addToCartSecondProduct();
		actions.clickOnCart();
		actions.verifyCartPageDisplayed();
		driver.findElement(By.className("cart_quantity_delete")).click();
		Thread.sleep(2000);
		List<WebElement> cartiteams = driver.findElements(By.xpath("//tr[contains(@id,'product')]"));
		Assert.assertEquals(cartiteams.size(), 1, "Product was not removed from cart");
	}
}
