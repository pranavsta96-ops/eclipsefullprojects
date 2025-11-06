package PracticeSelenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class AdiDemo {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/"); //launch the website 
		
		driver.manage().window().maximize();
		WebElement name =driver.findElement(By.xpath("//input[@id='name']"));
		name.sendKeys("Aditya Singh");
		
		WebElement country =driver.findElement(By.xpath("//select[@id='country']"));
		Select select = new Select(country);
		select.selectByVisibleText("India");
		
		
		
		
	}

}
