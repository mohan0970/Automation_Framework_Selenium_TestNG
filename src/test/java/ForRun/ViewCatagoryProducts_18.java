package ForRun;

import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import Base.Base;

public class ViewCatagoryProducts_18 extends Base{

	@Test()
	public void viewCatagoryProducts() throws InterruptedException
	{
		navigateToUrl();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement category = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("left-sidebar")));
		assertTrue(category.isDisplayed(), "Category is not visible");
		
		driver.findElement(By.xpath("//a[contains(.,'Women')]")).click();
		
		WebElement dressBtn = driver.findElement(By.xpath("//a[contains(@href,'/category_products/1')]"));
		((JavascriptExecutor)driver).executeScript("arguments[0].click()", dressBtn);
		
		boolean womenSection =  driver.findElement(By.xpath("//h2[@class='title text-center']")).isDisplayed();
		assertTrue(womenSection, "Women - Dress Products is not visible");
		driver.findElement(By.xpath("//a[contains(.,'Men')]")).click();
		
		WebElement TshirtBtn = driver.findElement(By.xpath("//a[contains(.,'Tshirts')]"));
		((JavascriptExecutor)driver).executeScript("arguments[0].click()", TshirtBtn);
		
		boolean menCatagory = driver.findElement(By.xpath("//h2[@class='title text-center']")).isDisplayed();
		assertTrue(menCatagory, "Men - Tshirts Products is not visible");
		
	}
}
