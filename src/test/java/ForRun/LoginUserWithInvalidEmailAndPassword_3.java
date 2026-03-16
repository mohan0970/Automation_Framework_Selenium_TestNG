package ForRun;
import utils.CommonActions;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.Base;
public class LoginUserWithInvalidEmailAndPassword_3 extends Base{
	
	@Test
	public void invalidDetails()
	{
		navigateToUrl();
		CommonActions actions = new CommonActions(driver);
		actions.verifyHomePageVisible();
		actions.clickSignupLogin();
		actions.verifyLoginPageIsVisible();
		actions.loginUser("jp@gmail.com", "25465");
		boolean loginErrorMessage = driver.findElement(By.xpath("//p[contains(text(),'Your email or password is incorrect!')]")).isDisplayed();
		Assert.assertTrue(loginErrorMessage, "Error message is not visible");
	}

}
