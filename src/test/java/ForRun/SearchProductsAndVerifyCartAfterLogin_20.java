package ForRun;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.Base;
import utils.CommonActions;

public class SearchProductsAndVerifyCartAfterLogin_20 extends Base{

	@Test()
	public void searchProductsAndVerifyCartAfterLogin()
	{
		navigateToUrl();
		CommonActions actions = new CommonActions(driver);
		actions.clickProducts();
		actions.verifyUserNavigateToAllProductsPage();
		String searchedProduct = actions.enterProductNameAndSearch("Summer White Top");
		boolean  searchedProductVisible = driver.findElement(By.xpath("//div[@class='productinfo text-center']")).isDisplayed();
		assertTrue(searchedProductVisible, "Searched product is not visible");
		
		WebElement addToCart = driver.findElement(By.xpath("(//a[contains(.,'Add to cart')])[1]"));
		((JavascriptExecutor)driver).executeScript("arguments[0].click()", addToCart);
		WebElement continueShopping = driver.findElement(By.xpath("//button[text()='Continue Shopping']"));
	    continueShopping.click();
	    
	    actions.clickOnCart();
	    
	    String productInCart = driver.findElement(By.xpath("//td[@class='cart_description']/h4/a")).getText();
	    Assert.assertEquals(searchedProduct, productInCart, "Product is not added in cart");
	    
	    actions.clickSignupLogin();
	    actions.loginUser("mohanjagadabi@gmail.com", "MohanJ");
	    actions.clickOnCart();
	    
	    String productInCartAfterLogin = driver.findElement(By.xpath("//td[@class='cart_description']/h4/a")).getText();
	    Assert.assertEquals(searchedProduct, productInCartAfterLogin, "Product in cart after login is not added in cart");
	    
	   
	    
		
	}
	
}
