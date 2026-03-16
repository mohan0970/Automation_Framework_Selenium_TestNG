package ForRun;

import org.testng.annotations.Test;

import Base.Base;
import utils.CommonActions;
public class PlaceOrderLoginBeforeCheckout_16 extends Base{

	@Test()
	public void loginBeforeCheckout()
	{
		navigateToUrl();
		CommonActions actions = new CommonActions(driver);
		actions.verifyHomePageVisible();
		actions.clickSignupLogin();
		actions.loginUser("mohanjagadabi@gmail.com", "MohanJ");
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
