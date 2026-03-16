package ForRun;

import org.testng.annotations.Test;

import Base.Base;
import utils.CommonActions;

public class PlaceOrderRegisterBeforeCheckout_15 extends Base{

	@Test()
	public void registerBeforeCheckout()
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
		actions.verifyAddressDetailsAndReviewYourOrder();
		actions.enterDescriptionInCommentTextAreaAndClickPlaceOrder();
		actions.enterPaymentDetails();
		actions.clickPayAndConfirmOrderButton();
		actions.verifySucessMsgForOrder();
		actions.deleteAccount();
		actions.verifyAccountDeletedAndClickContinueButton();
	}
}
