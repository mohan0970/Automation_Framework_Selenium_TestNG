package ForRun;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.Base;
import utils.CommonActions;
public class ContactUsForm_6 extends Base{

	@Test
	public void contactUs()
	{
		navigateToUrl();
		CommonActions actions = new CommonActions(driver);
		actions.verifyHomePageVisible();
		driver.findElement(By.xpath("//a[contains(text(),'Contact us')]")).click();
		boolean verifyGetInTouch =  driver.findElement(By.xpath("//h2[text()='Get In Touch']")).isDisplayed();
		Assert.assertTrue(verifyGetInTouch, "Get in touch is not visible");
		driver.findElement(By.name("name")).sendKeys("Mohan");
		driver.findElement(By.name("email")).sendKeys("mohanjagadabi@gmail.com");
		driver.findElement(By.name("subject")).sendKeys("Automation Testing");
		driver.findElement(By.id("message")).sendKeys("Truth is the beautiful thing to say");
		
		WebElement fileInput = driver.findElement(By.name("upload_file"));
		fileInput.sendKeys("C:\\Users\\DELL\\Downloads\\Mohan Jagadabi.Resume.pdf");
		
		WebElement submitbutton = driver.findElement(By.name("submit"));
		((JavascriptExecutor)driver).executeScript("arguments[0].click();", submitbutton);
		
		Alert alert = driver.switchTo().alert();
		alert.accept();
		
		boolean successMsg = driver.findElement(By.xpath("//div[@class,'status alert alert-success']")).isDisplayed();
		Assert.assertTrue(successMsg, "Success meassage is not visible");
		
		driver.findElement(By.linkText("Home")).click();
		
		actions.verifyHomePageVisible();
		
		
		
		
	}
}
