package ForRun;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import org.openqa.selenium.JavascriptExecutor;

import Base.Base;
import utils.CommonActions;

public class VerifyProducts_8 extends Base{

		@Test()
		public void verifyProduct()
		{
			navigateToUrl();
			CommonActions actions = new CommonActions(driver);
			actions.verifyHomePageVisible();
			actions.clickProducts();
			actions.verifyUserNavigateToAllProductsPage();
			WebElement viewProduct = driver.findElement(By.xpath("(//a[text()='View Product'])[1]"));

			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", viewProduct);

			viewProduct.click();
			
			boolean productName = driver.findElement(By.xpath("//div[@class='product-information']/h2")).isDisplayed();
			assertTrue(productName, "Product name is not visible");
			boolean category = driver.findElement(By.xpath("//p[contains(text(),'Category')]")).isDisplayed();
			assertTrue(category, "category is not visible");
			boolean Quantity = driver.findElement(By.xpath("//label[text()='Quantity:']/preceding-sibling::span")).isDisplayed();
			assertTrue(Quantity, "Quantity is not visible");
			boolean Availability = driver.findElement(By.xpath("//b[text()='Availability:']/parent::p")).isDisplayed();
			assertTrue(Availability, "Availability name is not visible");
			boolean Condition = driver.findElement(By.xpath("//b[text()='Condition:']/parent::p")).isDisplayed();
			assertTrue(Condition, "Condition name is not visible");
			boolean Brand = driver.findElement(By.xpath("//b[text()='Brand:']/parent::p")).isDisplayed();
			assertTrue(Brand, "Brand is not visible");
			

			
		}
	
}
