package ForRun;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.Base;
import utils.CommonActions;
public class AddProductsInCart_12 extends Base{

	@Test()
	public void addProductsInCart()
	{
		navigateToUrl();
		CommonActions actions = new CommonActions(driver);
		actions.verifyHomePageVisible();
		actions.clickProducts();
		actions.addToCartFirstProduct();
		actions.addToCartSecondProduct();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		List<WebElement> cartItems = wait.until(
		        ExpectedConditions.presenceOfAllElementsLocatedBy(
		                By.xpath("//tr[contains(@id,'product')]")));
		Assert.assertEquals(cartItems.size(), 2 , "Two products are not added to the cart");
		
		List<WebElement> price = driver.findElements(By.xpath("//td[@class='cart_price']/p"));
		List<WebElement> Quantity = driver.findElements(By.xpath("//td[@class='cart_quantity']/button"));
		List<WebElement> Total = driver.findElements(By.xpath("//td[@class='cart_total']/p"));
		
		Assert.assertEquals(price.size(), 2, "Price not correct");
		Assert.assertEquals(Quantity.size(), 2, "Quantity not correct");
		Assert.assertEquals(Total.size(), 2, "Total correct");
		
	}
}
