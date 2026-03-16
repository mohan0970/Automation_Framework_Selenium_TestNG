package ForRun;

import org.testng.annotations.Test;

import Base.Base;
import utils.CommonActions;
public class verifySubscriptionInCart_11 extends Base{

	@Test()
	public void verifySubscriptionInCartPage()
	{
		navigateToUrl();
		CommonActions actions = new CommonActions(driver);
		actions.verifyHomePageVisible();
		actions.clickOnCart();
		actions.scrollToFooter();
		actions.verifySubscriptionText();
		actions.enterEmailAndClick();
		actions.verifySucessMsg();
		
		
	}
}
