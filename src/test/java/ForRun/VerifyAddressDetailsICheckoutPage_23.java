package ForRun;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.Base;
import utils.CommonActions;

public class VerifyAddressDetailsICheckoutPage_23 extends Base{

	@Test()
	public void verifyAddressDetailsICheckoutPage()
	{
		navigateToUrl();
		CommonActions actions = new CommonActions(driver);
		actions.verifyHomePageVisible();
		actions.clickSignupLogin();
		actions.signUpAndCreateAccount();
		actions.verifyAccountCreatedAndClickContinueButton();
		actions.verifyLoggedInUsernameVisible();
		actions.addToCartFirstProduct();
		actions.addToCartSecondProduct();
		actions.clickOnCart();
		actions.verifyCartPageDisplayed();
		actions.proceedToCheckout();
		String expectedAddress = "Hyderabad Telengana 500032";
		String deliveryAddress = driver.findElement(By.xpath("//ul[@id='address_delivery']//li[contains(@class,'address_city')]")).getText();
		Assert.assertEquals(deliveryAddress, expectedAddress, "Delivery address does not match registration address");
		String bilingaddress = driver.findElement(By.xpath("//ul[@id='address_invoice']//li[contains(@class,'address_city')]")).getText();
		Assert.assertEquals(bilingaddress, expectedAddress, "Billing address does not match registration address");
		actions.deleteAccount();
		actions.verifyAccountDeletedAndClickContinueButton();
		
	}
}
