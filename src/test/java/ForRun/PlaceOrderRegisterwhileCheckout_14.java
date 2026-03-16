package ForRun;

import org.testng.annotations.Test;

import Base.Base;
import utils.CommonActions;

public class PlaceOrderRegisterwhileCheckout_14 extends Base{

	@Test()
	public void registerWhileCheckout()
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
		actions.deleteAccount();
		actions.verifyAccountDeletedAndClickContinueButton();
		
		
	}
}
