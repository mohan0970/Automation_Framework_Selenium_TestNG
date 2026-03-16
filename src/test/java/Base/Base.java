package Base;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Base {
	protected WebDriver driver;
	@BeforeMethod()
	public void launchBrowser()
	{

		driver = new ChromeDriver();
	}
	
	public void navigateToUrl()
	{
		driver.get("https://automationexercise.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}
	
	public void handleGoogleVignette() 
	{
	    if(driver.getCurrentUrl().contains("google_vignette"))
	    {
	        driver.navigate().back();
	    }
	}
	
	@AfterMethod()
	public void closeBrowser()
	{
		driver.quit();
	}
}
