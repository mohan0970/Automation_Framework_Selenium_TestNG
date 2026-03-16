package ForRun;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import Base.Base;

public class LoginUserWithValidEmailAndPassword_2 extends Base{

	@Test()
	public void login()
	{
		navigateToUrl();
		boolean homePageVisible =  driver.findElement(By.id("slider")).isDisplayed();
		Assert.assertTrue(homePageVisible, "Home page is not visible");
		
		driver.findElement(By.xpath("//a[contains(text(),'Signup / Login')]")).click();
		
		boolean loginToYourAccountVisible = driver.findElement(By.xpath("//h2[text()='Login to your account']")).isDisplayed();
		Assert.assertTrue(loginToYourAccountVisible, "Login to your account is not visible");
		
		driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys("mohanjagadabi@gmail.com");
		driver.findElement(By.name("password")).sendKeys("MohanJ");
		driver.findElement(By.xpath("//button[@data-qa='login-button']")).click();
		
		boolean loggedInUserIsVisible = driver.findElement(By.xpath("//a[contains(text(),'Logged in as')]")).isDisplayed();
		Assert.assertTrue(loggedInUserIsVisible, "Logged in user name is not visible");
		
		driver.findElement(By.xpath("//a[contains(text(),'Delete Account')]")).click();
		
		boolean accountDeleteVisible = driver.findElement(By.xpath("//b[text()='Account Deleted!']")).isDisplayed();
		Assert.assertTrue(accountDeleteVisible, "Account delete is not visible");
	}
}
