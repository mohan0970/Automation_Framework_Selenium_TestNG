package ForRun;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import Base.Base;
import utils.CommonActions;

public class DownloadInvoiceAfterPurchaseOrder_24 extends Base{

	@Test()
	public void downloadInvoiceAfterPurchaseOrde()
	{
		navigateToUrl();
		CommonActions actions = new CommonActions(driver);
		actions.verifyHomePageVisible();
		actions.addToCartFirstProduct();
		actions.addToCartSecondProduct();
		actions.clickOnCart();
		actions.verifyCartPageDisplayed();
		actions.proceedToCheckout();
		actions.clickRegisterAndLoginOnCheckout();
		actions.signUpAndCreateAccount();
		actions.verifyAccountCreatedAndClickContinueButton();
		actions.verifyLoggedInUsernameVisible();
		actions.clickOnCart();
		actions.proceedToCheckout();
		actions.verifyAddressDetailsAndReviewYourOrder();
		actions.enterDescriptionInCommentTextAreaAndClickPlaceOrder();
		actions.enterPaymentDetails();
		actions.clickPayAndConfirmOrderButton();
		actions.verifySucessMsgForOrder();
		actions.downloadInvoice();
		driver.findElement(By.xpath("//a[@data-qa='continue-button']")).click();
		actions.deleteAccount();
		actions.verifyAccountDeletedAndClickContinueButton();
		
		
		

	}
}
