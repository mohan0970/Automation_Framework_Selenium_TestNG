package ForRun;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import Base.Base;
import utils.CommonActions;

public class LogOutUser_4 extends Base{

	@Test
	public void logOut()
	{
		navigateToUrl();
		CommonActions actions = new CommonActions(driver);
		actions.verifyHomePageVisible();
		actions.clickSignupLogin();
		actions.verifyLoginPageIsVisible();
		actions.loginUser("mohanjagadabi@gmail.com", "MohanJ");
		actions.verifyLoggedInUsernameVisible();
		actions.logOut();
		actions.verifyLoginPageIsVisible();
		
		
	}
}
