package PracticeSelenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class AutomateQAPractice {
	
	static void pause() throws InterruptedException
	{
		Thread.sleep(1000);
	}

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://qa-practice.razvanvancea.ro/auth_ecommerce.html");
		driver.manage().window().maximize();
		Actions act = new Actions(driver);
	
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("admin@admin.com"); pause();
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("admin123"); pause();
		driver.findElement(By.xpath("//button[@id='submitLoginBtn']")).click(); pause();
		
		driver.findElement(By.xpath("//body[1]/div[1]/div[1]/div[2]/section[2]/div[1]/div[1]/div[1]/button[1]")).click();
		
		WebElement qyt =driver.findElement(By.xpath("//input[@type='number']"));
		qyt.click();
		
		for(int i=0;i<=3;i++)
		{
			act.sendKeys(Keys.ARROW_UP).perform();
			Thread.sleep(1000);
		}
		
		driver.findElement(By.xpath("//button[text()='PROCEED TO CHECKOUT']")).click(); pause();
		act.keyDown(Keys.TAB).keyUp(Keys.TAB).sendKeys("7000350658").perform(); pause();
		act.keyDown(Keys.TAB).keyUp(Keys.TAB).sendKeys("Civil Lines, Satna").perform(); pause();
		act.keyDown(Keys.TAB).keyUp(Keys.TAB).sendKeys("Satna").perform(); pause();
		
		WebElement country =driver.findElement(By.xpath("//select[@id='countries_dropdown_menu']"));
		Select select = new Select(country); 
		select.selectByVisibleText("India"); 
		driver.findElement(By.xpath("//button[@id='submitOrderBtn']")).click(); pause();
		
		
		driver.findElement(By.xpath("//a[@id='logout']")).click(); pause();
		
		driver.quit();
		

		
	}

}
