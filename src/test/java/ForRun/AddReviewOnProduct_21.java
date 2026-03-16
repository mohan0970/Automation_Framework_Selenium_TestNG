package ForRun;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import Base.Base;
import utils.CommonActions;

public class AddReviewOnProduct_21 extends Base{

	@Test()
	public void addReviewOnProduct()
	{
		navigateToUrl();
		CommonActions actions = new CommonActions(driver);
		actions.clickProducts();
		actions.verifyUserNavigateToAllProductsPage();
		actions.viewProduct();
		boolean verifyReview = driver.findElement(By.xpath("//a[text()='Write Your Review']")).isDisplayed();
		assertTrue(verifyReview, "Write Your Review is not visible");
		driver.findElement(By.id("name")).sendKeys("Mohan");
		driver.findElement(By.id("email")).sendKeys("mohanjagadabi@gmail.com");
		driver.findElement(By.id("review")).sendKeys("Truth is the beautiful thing to say");
		
		driver.findElement(By.id("button-review")).click();
		
		boolean verifyMsgForReview = driver.findElement(By.xpath("//div[@class='alert-success alert']/span")).isDisplayed();
		assertTrue(verifyMsgForReview, "Thank you for your review is not visible");
	}
}
