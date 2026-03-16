package ForRun;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.Base;

public class RegisterUser_1 extends Base{
	
	
	
	@Test
	public void registerUser ()
	{
		navigateToUrl();
		
		boolean sliderVisible = driver.findElement(By.id("slider")).isDisplayed();
		Assert.assertTrue(sliderVisible, "The home page is not displayed");
		
		driver.findElement(By.xpath("//a[contains(text(),'Signup / Login')]")).click();
		boolean newUserSignUp =  driver.findElement(By.xpath("//h2[text()='New User Signup!']")).isDisplayed();
		Assert.assertTrue(newUserSignUp, "New User Signup! is not displayed");
		
		//
		
		driver.findElement(By.xpath("//input[@name='name']")).sendKeys("Mohan");
		
		String email = "Mohan" + System.currentTimeMillis() + "@gmail.com";
		driver.findElement(By.xpath("(//input[@name='email'])[2]")).sendKeys(email);
		
		driver.findElement(By.xpath("//button[text()='Signup']")).click();
		
		boolean enterAccountInformation = driver.findElement(By.xpath("//b[text()='Enter Account Information']")).isDisplayed();
		Assert.assertTrue(enterAccountInformation, "Enter Account Information is not displayed");
		
		driver.findElement(By.id("password")).sendKeys("MohanNp");
		
		WebElement days =  driver.findElement(By.id("days"));
		Select day = new Select(days);
		day.selectByVisibleText("4");
		
		WebElement months =  driver.findElement(By.id("months"));
		Select month = new Select(months);
		month.selectByIndex(8);
		
		WebElement years =  driver.findElement(By.id("years"));
		Select year = new Select(years);
		year.selectByValue("2001");
		
		driver.findElement(By.id("newsletter")).click();
		driver.findElement(By.id("optin")).click();
		
		driver.findElement(By.id("first_name")).sendKeys("Mohan");
		driver.findElement(By.id("last_name")).sendKeys("Jagadabi");
		driver.findElement(By.id("company")).sendKeys("Conin Technologies PVT LTD");
		driver.findElement(By.id("address1")).sendKeys("Hyderabad Telangana 500032");
		driver.findElement(By.id("address2")).sendKeys("Gachibowli");
		
		WebElement country = driver.findElement(By.id("country"));
		Select c = new Select(country);
		c.selectByValue("India");
		driver.findElement(By.id("state")).sendKeys("Telangana");
		driver.findElement(By.id("city")).sendKeys("Hyderabad");
		driver.findElement(By.id("zipcode")).sendKeys("500032");
		driver.findElement(By.id("mobile_number")).sendKeys("7702840709");
		
		driver.findElement(By.xpath("//button[text()='Create Account']")).click();
		
		boolean accountCreated = driver.findElement(By.xpath("//b[text()='Account Created!']")).isDisplayed();
		Assert.assertTrue(accountCreated, "Account created is not displayed");
		
		driver.findElement(By.xpath("//a[text()='Continue']")).click();
		
		boolean userName = driver.findElement(By.xpath("//a[contains(text(),'Logged in as')]")).isDisplayed();
		Assert.assertTrue(userName, "User Name is not displayed");
		
		driver.findElement(By.xpath("//a[contains(text(),'Delete Account')]")).click();
		
		boolean accountDelete = driver.findElement(By.xpath("//b[text()='Account Deleted!']")).isDisplayed();
		Assert.assertTrue(accountDelete, "Account deleted is not displayed");
		
		driver.findElement(By.xpath("//a[@data-qa='continue-button']")).click();
		
	} 
	
		
}
