package utils;
import static org.testng.Assert.assertTrue;

import java.io.File;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
public class CommonActions{

	WebDriver driver;
	
	public CommonActions(WebDriver driver) {
		this.driver=driver;
	}

	public void verifyHomePageVisible()
	{
		boolean homePageVisible =  driver.findElement(By.id("slider")).isDisplayed();
		Assert.assertTrue(homePageVisible, "Home page is not visible");
		
	}
	
	public void clickSignupLogin()
	{
		driver.findElement(By.linkText("Signup / Login")).click();
	}
	
	public void verifyLoginPageIsVisible()
	{
		boolean loginToYourAccountVisible = driver.findElement(By.xpath("//h2[contains(text(),'Login to your account')]")).isDisplayed();
		Assert.assertTrue(loginToYourAccountVisible, "Login to your account is not visible");
		
	}
	
	public void loginUser(String email, String password)
	{
	    driver.findElement(By.name("email")).sendKeys(email);
	    driver.findElement(By.name("password")).sendKeys(password);
	    driver.findElement(By.xpath("//button[contains(text(),'Login')]")).click();
	}
	
	
	public void verifyLoggedInUsernameVisible()
	{
//		boolean loggedInUserIsVisible = driver.findElement(By.xpath("//a[contains(text(),'Logged in as')]")).isDisplayed();
//		Assert.assertTrue(loggedInUserIsVisible, "Logged in user name is not visible");
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement loggedInUserIsVisible= wait.until(ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("//a[contains(text(),'Logged in as')]")));
		Assert.assertTrue(loggedInUserIsVisible.isDisplayed(), "Logged in user name is not visible");
		
	}
	
	public void logOut()
	{
		driver.findElement(By.xpath("//a[contains(text(),'Logout')]")).click();
	}
	
	public void clickProducts()
	{
		WebElement productButton = driver.findElement(By.xpath("//a[contains(text(),'Products')]"));
		((JavascriptExecutor)driver).executeScript("arguments[0].click()", productButton);
		
	}
	
	public void verifyUserNavigateToAllProductsPage()
	{
		boolean verifyAllProductsPage = driver.findElement(By.id("advertisement")).isDisplayed();
		assertTrue(verifyAllProductsPage, "All products page is not visible");
	}
	
	public void scrollToFooter()
	{
		((JavascriptExecutor)driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");
	}
	
	public void verifySubscriptionText()
	{
		boolean veriftSubscriptionText = driver.findElement(By.xpath("//h2[text()='Subscription']")).isDisplayed();
		assertTrue(veriftSubscriptionText, "Subcription Text is not visible");
	}
	
	public void enterEmailAndClick()
	{
		driver.findElement(By.id("susbscribe_email")).sendKeys("mohanjagadabi@gmail.com");
		driver.findElement(By.id("subscribe")).click();
	}
	
	public void verifySucessMsg()
	{
//		boolean successMsg = driver.findElement(By.id("success-subscribe")).isDisplayed();
//		assertTrue(successMsg, "Subscription success message is not visible");
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		WebElement message = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("success-subscribe")));
		assertTrue(message.isDisplayed(), "Success message is not visible");
	}
	
	public void clickOnCart()
	{
		driver.findElement(By.linkText("Cart")).click();
	}
	
	public void verifyCartPageDisplayed()
	{
		boolean cartPage = driver.findElement(By.id("cart_info")).isDisplayed();
		assertTrue(cartPage, "Cart page is not displayed");
		
	}
	
	public void addToCartFirstProduct()
	{
	    WebElement firstProduct = driver.findElement(By.xpath("(//div[@class='product-image-wrapper'])[1]"));

	    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", firstProduct);

	    Actions actions = new Actions(driver);
	    actions.moveToElement(firstProduct).pause(Duration.ofSeconds(1)).perform();

	    WebElement addBtn = firstProduct.findElement(By.xpath(".//a[contains(@class,'add-to-cart')]"));
	    ((JavascriptExecutor) driver).executeScript("arguments[0].click()", addBtn);

	    WebElement continueShopping = driver.findElement(By.xpath("//button[text()='Continue Shopping']"));
	    continueShopping.click();
	}
	
	public void addToCart()
	{
		driver.findElement(By.xpath("//button[contains(.,'Add to cart')]")).click();
	}
	
	 public String verifyProductIsDisplayedInCartPage()
	 {
		 return driver.findElement(By.xpath("//tbody/tr//h4")).getText();
		
	 }
	
	public void addToCartSecondProduct()
	{
	    WebElement secondProduct = driver.findElement(By.xpath("(//div[@class='product-image-wrapper'])[2]"));

	    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", secondProduct);

	    Actions actions = new Actions(driver);
	    actions.moveToElement(secondProduct).pause(Duration.ofSeconds(1)).perform();

	    WebElement addBtn = secondProduct.findElement(By.xpath(".//a[contains(@class,'add-to-cart')]"));
	    ((JavascriptExecutor) driver).executeScript("arguments[0].click()", addBtn);

	    WebElement viewCart = driver.findElement(By.xpath("//u[text()='View Cart']"));
	    viewCart.click();
	}
	
	public void viewProduct()
	{
		 WebElement viewProduct =  driver.findElement(By.xpath("(//a[text()='View Product'])[1]"));
		 ((JavascriptExecutor)driver).executeScript("arguments[0].click()", viewProduct);
	}
	
	public void verifyProductdetailPage()
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		WebElement productDetail =  wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("product-information")));
		
	}
	
	public void proceedToCheckout()
	{
		driver.findElement(By.xpath("//a[contains(text(),'Proceed To Checkout')]")).click();
	}
	
	public void clickRegisterAndLoginOnCheckout()
	{
		driver.findElement(By.xpath("//u[contains(text(),'Register / Login')]")).click();
	}
	
	public void signUpAndCreateAccount()
	{
		
		driver.findElement(By.xpath("//input[@name='name']")).sendKeys("Mohan");
		
		String email = "Mohan" + System.currentTimeMillis() + "@gmail.com";
		driver.findElement(By.xpath("(//input[@name='email'])[2]")).sendKeys(email);
		
		driver.findElement(By.xpath("//button[text()='Signup']")).click();
		
		boolean enterAccountInformation = driver.findElement(By.xpath("//b[text()='Enter Account Information']")).isDisplayed();
		Assert.assertTrue(enterAccountInformation, "Enter Account Information is not displayed");
		
		driver.findElement(By.id("password")).sendKeys("MohanNp");
		
		WebElement days =  driver.findElement(By.id("days"));
		Select day = new Select(days);
		day.selectByVisibleText("4");
		
		WebElement months =  driver.findElement(By.id("months"));
		Select month = new Select(months);
		month.selectByIndex(8);
		
		WebElement years =  driver.findElement(By.id("years"));
		Select year = new Select(years);
		year.selectByValue("2001");
		
		driver.findElement(By.id("newsletter")).click();
		driver.findElement(By.id("optin")).click();
		
		driver.findElement(By.id("first_name")).sendKeys("Mohan");
		driver.findElement(By.id("last_name")).sendKeys("Jagadabi");
		driver.findElement(By.id("company")).sendKeys("Conin Technologies PVT LTD");
		
		driver.findElement(By.id("address1")).sendKeys("Hyderabad Telangana 500032");
		driver.findElement(By.id("address2")).sendKeys("Gachibowli");
		
		WebElement country = driver.findElement(By.id("country"));
		Select c = new Select(country);
		c.selectByValue("India");
		driver.findElement(By.id("state")).sendKeys("Telengana");
		driver.findElement(By.id("city")).sendKeys("Hyderabad");
		driver.findElement(By.id("zipcode")).sendKeys("500032");
		driver.findElement(By.id("mobile_number")).sendKeys("7702840709");
		
		driver.findElement(By.xpath("//button[text()='Create Account']")).click();
	}
	
	public void verifyAccountCreatedAndClickContinueButton()
	{
		boolean accountCreated = driver.findElement(By.xpath("//b[text()='Account Created!']")).isDisplayed();
		Assert.assertTrue(accountCreated, "Account created is not displayed");
		
		driver.findElement(By.xpath("//a[text()='Continue']")).click();
	}
	
	public void verifyAddressDetailsAndReviewYourOrder()
	{
		boolean addressDetails =  driver.findElement(By.id("address_delivery")).isDisplayed();
		assertTrue(addressDetails, "Address details is not visible");
		
		boolean orderDetails =  driver.findElement(By.xpath("//h2[contains(text(),'Review Your Order')]")).isDisplayed();
		assertTrue(orderDetails, "Review your order is not visible");
	}
	
	public void enterDescriptionInCommentTextAreaAndClickPlaceOrder()
	{
		driver.findElement(By.name("message")).sendKeys("Truth is the beautiful thing to say");
		driver.findElement(By.linkText("Place Order")).click();
	}
	
	public void enterPaymentDetails()
	{
		driver.findElement(By.name("name_on_card")).sendKeys("Debit Card");
		driver.findElement(By.name("card_number")).sendKeys("010102020303");
		driver.findElement(By.name("cvc")).sendKeys("653");
		driver.findElement(By.name("expiry_month")).sendKeys("08");
		driver.findElement(By.name("expiry_year")).sendKeys("2028");
	}
	
	public void clickPayAndConfirmOrderButton()
	{
		WebElement payConfirm =  driver.findElement(By.id("submit"));
		((JavascriptExecutor)driver).executeScript("arguments[0].click()", payConfirm);
	}
	
	public void verifySucessMsgForOrder()
	{
		boolean orderMsg = driver.findElement(By.xpath("//p[contains(text(),'Congratulations! Your order has been confirmed!')]")).isDisplayed();
		assertTrue(orderMsg, "Your order has not been placed successfully!");
	}
	
	public void deleteAccount()
	{
		driver.findElement(By.xpath("//a[contains(text(),'Delete Account')]")).click();
		
	}
	
	public void verifyAccountDeletedAndClickContinueButton()
	{
		boolean accountDelete = driver.findElement(By.xpath("//b[text()='Account Deleted!']")).isDisplayed();
		Assert.assertTrue(accountDelete, "Account deleted is not displayed");
		
		driver.findElement(By.xpath("//a[@data-qa='continue-button']")).click();
		
	}
	
	public String enterProductNameAndSearch(String product)
	{
		driver.findElement(By.id("search_product")).sendKeys(product);
		driver.findElement(By.id("submit_search")).click();
		
		return product;
	}
	
	public void downloadInvoice()
	{
		driver.findElement(By.linkText("Download Invoice")).click();
		File file = new File("C:\\Users\\DELL\\Downloads\\invoice.txt");
		Assert.assertTrue(file.exists(), "Invoice file was not downloaded");
	}
	
	public void skipAds()
	{
	    List<WebElement> closeAd = driver.findElements(By.xpath("//*[contains(@aria-label,'Close')]"));

	    if(closeAd.size() > 0)
	    {
	        closeAd.get(0).click();
	    }
	}
	
	
}
