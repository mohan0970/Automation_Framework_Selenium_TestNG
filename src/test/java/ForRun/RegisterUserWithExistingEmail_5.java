package ForRun;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.Base;
import utils.CommonActions;

public class RegisterUserWithExistingEmail_5 extends Base{

	@Test
	public void userWithExistingEmail()
	{
		navigateToUrl();
		CommonActions actions = new CommonActions(driver);
		actions.verifyHomePageVisible();
		actions.clickSignupLogin();
		boolean verifyNewUserSignUp = driver.findElement(By.xpath("//h2[contains(text(),'New User Signup!')]")).isDisplayed();
		Assert.assertTrue(verifyNewUserSignUp, "New user sign up is not visible");
		driver.findElement(By.name("name")).sendKeys("Mohan");
		driver.findElement(By.xpath("//input[@data-qa='signup-email']")).sendKeys("mohanjagadabi@gmail.com");
		driver.findElement(By.xpath("//button[text()='Signup']")).click();
		boolean verifyEmailAddressAlreadyExit = driver.findElement(By.xpath("//p[contains(text(),'Email Address already exist!')]")).isDisplayed();
		Assert.assertTrue(verifyEmailAddressAlreadyExit, "Verify email address already exit is not visible");
	}
}
