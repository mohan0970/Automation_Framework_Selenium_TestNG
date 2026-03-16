package ForRun;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import Base.Base;
import utils.CommonActions;
public class SearchProduct_9 extends Base{

	@Test
	public void searchProduct()
	{
		navigateToUrl();
		CommonActions actions = new CommonActions(driver);
		actions.verifyHomePageVisible();
		actions.clickProducts();
		actions.verifyUserNavigateToAllProductsPage();
		String productName = "Sleeveless Dress";
		driver.findElement(By.id("search_product")).sendKeys(productName);
		driver.findElement(By.id("submit_search")).click();
		boolean searchProduct = driver.findElement(By.xpath("//h2[text()='Searched Products']")).isDisplayed();
		assertTrue(searchProduct, "Search product is not visible");
		boolean productRelated = driver.findElement(By.xpath("//div[@class='features_items']")).isDisplayed();
		assertTrue(productRelated, "Product related data is not visible");
		
	}
}
