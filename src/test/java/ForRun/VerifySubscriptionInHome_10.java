package ForRun;

import org.testng.annotations.Test;

import Base.Base;
import utils.CommonActions;

public class VerifySubscriptionInHome_10 extends Base{

	@Test()
	public void subscriptionInHomePage()
	{
		navigateToUrl();
		CommonActions actions = new CommonActions(driver);
		actions.verifyHomePageVisible();
		actions.scrollToFooter();
		actions.verifySubscriptionText();
		actions.enterEmailAndClick();
		actions.verifySucessMsg();
	}
}
