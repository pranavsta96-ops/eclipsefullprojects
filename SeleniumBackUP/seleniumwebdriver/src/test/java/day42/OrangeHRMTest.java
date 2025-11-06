package day42;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

/* (1) Open Application
 * (2) Test logo presence
 * (3) Login
 * (4) Close
 */

public class OrangeHRMTest {
 
	WebDriver driver;
	ChromeOptions options = new ChromeOptions();
	JavascriptExecutor js = (JavascriptExecutor) driver;

	
	@Test(priority=1)
	void openapp()
	{
		options.addArguments("--incognito");
		driver= new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://practice.expandtesting.com/login");
		driver.manage().window().maximize();
	}
	
	@Test(priority=2)
	void testlogo() throws InterruptedException
	{
		boolean logostatus =driver.findElement(By.xpath("//a[@aria-label='SUT']")).isDisplayed();
		if(logostatus==true)
		{
			System.out.println("Test Logo Validation: -Logo Displayed!");
		}
		else
		{
			System.out.println("Test Logo Validation: -Logo Not Displayed!");
		}
		Thread.sleep(3000);
	}
	
	@Test(priority=3)
	void login()
	{
		WebElement credentialblock =driver.findElement(By.xpath("//div[@class='card-body']"));
		js.executeScript("arguments[0].scrollIntoView();", credentialblock);
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys("practice");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("SuperSecretPassword!");
		WebElement button =driver.findElement(By.xpath("//button[@id='submit-login']"));
		js.executeScript("arguments[0].click()", button);
		
		WebElement loginmessage =driver.findElement(By.xpath("(//h4[contains(text(),'Welcome to the Secure Area. When you are done clic')])[1]"));
		
		if(loginmessage.getText().contains("Welcome"))
		{
			System.out.println("Login Validation: -Welcome text displayed!");
			
		}
		else
		{
			System.out.println("Login Validation: -Welcome text not displayed!");
		}
		
	}
	
	@Test(priority=4)
	void logout()
	{
		WebElement logout=driver.findElement(By.xpath("//i[@class='icon-2x icon-signout']"));
		js.executeScript("arguments[0].scrollIntoView();", logout);
		js.executeScript("arguments[0].click()", logout);
		
		
	}
	
	@Test(priority=5)
	void closeapp()
	{
		WebElement logouttext=driver.findElement(By.xpath("//b[normalize-space()='You logged out of the secure area!']"));
		
		if(logouttext.getText().equals("You logged out of the secure area!"))
		{
			System.out.println("Close App Validation - Text displayed!");
		}
		else
		{
			System.out.println("Close App Validation - Text not displayed!");
		}
		
		driver.close();
	}
	
	
}
