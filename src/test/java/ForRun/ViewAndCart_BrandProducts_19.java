package ForRun;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import Base.Base;
import utils.CommonActions;

public class ViewAndCart_BrandProducts_19 extends Base{

	@Test()
	public void brandProducts()
	{
		navigateToUrl();
		CommonActions actions = new CommonActions(driver);
		actions.clickProducts();
		
		boolean brands = driver.findElement(By.className("brands_products")).isDisplayed();
		assertTrue(brands, "Brands is not visible in left side bar");
		
		WebElement firstBrand =  driver.findElement(By.xpath("//a[@href='/brand_products/Babyhug']"));
		((JavascriptExecutor)driver).executeScript("arguments[0].click()", firstBrand);
		
		boolean brandPage = driver.findElement(By.xpath("//h2[@class='title text-center']")).isDisplayed();
		assertTrue(brandPage, "Brand Page is not visible");
		
		WebElement secondBrand =  driver.findElement(By.xpath("//a[@href='/brand_products/Biba']"));
		((JavascriptExecutor)driver).executeScript("arguments[0].click()", secondBrand);
		
		boolean secondBrandPage= driver.findElement(By.xpath("//h2[@class='title text-center']")).isDisplayed();
		assertTrue(secondBrandPage, "Second Brand Page is not visible");
		
		
	}
}
