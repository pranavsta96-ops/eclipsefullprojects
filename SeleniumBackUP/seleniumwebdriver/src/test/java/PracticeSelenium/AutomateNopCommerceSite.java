package PracticeSelenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class AutomateNopCommerceSite {

	public static void main(String[] args) throws InterruptedException {
		
	
		WebDriver driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions act = new Actions(driver);
		
		act.keyDown(Keys.TAB).keyUp(Keys.TAB).sendKeys("standard_user").perform();
		act.keyDown(Keys.TAB).keyUp(Keys.TAB).sendKeys("secret_sauce").perform();
		act.keyDown(Keys.TAB).keyUp(Keys.TAB).keyDown(Keys.ENTER).keyUp(Keys.ENTER).perform();
		
		driver.findElement(By.xpath("//button[@id='add-to-cart-sauce-labs-backpack']")).click();
		driver.findElement(By.xpath("//button[@id='add-to-cart-sauce-labs-bolt-t-shirt']")).click();
		driver.findElement(By.xpath("//button[@id='add-to-cart-sauce-labs-fleece-jacket']")).click();
		
		driver.findElement(By.xpath("//a[@class='shopping_cart_link']")).click();
		driver.findElement(By.xpath("//button[@id='checkout']")).click();
		driver.findElement(By.xpath("//input[@id='first-name']")).sendKeys("Pranav Singh");
		act.keyDown(Keys.TAB).keyUp(Keys.TAB).sendKeys("Kachwah").perform();
		act.keyDown(Keys.TAB).keyUp(Keys.TAB).sendKeys("485001").perform();
		driver.findElement(By.xpath("//input[@id='continue']")).click();
		driver.findElement(By.xpath("//button[@id='finish']")).click();
		
		WebElement thank =driver.findElement(By.xpath("//h2[normalize-space()='Thank you for your order!']"));
		
		if(thank.getText().contains("Thank"))
		{
			System.out.println("Test Case Pass!");
		}
		else
		{
			System.out.println("Test Case Fail!");
		}
		
		Thread.sleep(3000);
		
		driver.quit();

		
		
		


		
		
		

		
		
		
		
		
		
		
		
	}

}
