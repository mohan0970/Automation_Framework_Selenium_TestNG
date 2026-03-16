package ForRun;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.Base;
import utils.CommonActions;

public class AddToCartFromRecommendedItems_22 extends Base{

	@Test()
	public void addProductToCartFromRecommendedItems()
	{
		navigateToUrl();
		CommonActions actions = new CommonActions(driver);
		
		WebElement recommendedItems = driver.findElement(By.xpath("//h2[contains(text(),'recommended items')]"));
		((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true)", recommendedItems);
		
		assertTrue(recommendedItems.isDisplayed(), "RECOMMENDED ITEMS are not visible");
		
		String expectedProduct =
                driver.findElement(By.xpath("(//div[@class='productinfo text-center']/p)[1]")).getText();

		WebElement addToCart = driver.findElement(By.xpath("(//a[contains(.,'Add to cart')])[1]"));
		((JavascriptExecutor)driver).executeScript("arguments[0].click()", addToCart);
		
		 WebElement viewCart = driver.findElement(By.xpath("//u[text()='View Cart']"));
		   viewCart.click();
		   
		   String actualProduct = actions.verifyProductIsDisplayedInCartPage();
		   
		   Assert.assertEquals(actualProduct, expectedProduct, "Product is not displayed in cart correctly");
		   
	
		
	}
}
