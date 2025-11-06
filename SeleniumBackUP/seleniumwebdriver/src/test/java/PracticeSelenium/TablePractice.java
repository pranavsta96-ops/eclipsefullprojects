package PracticeSelenium;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TablePractice {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://practice.expandtesting.com/tables");
		driver.manage().window().maximize();
		
		List<WebElement>table =driver.findElements(By.xpath("//tr//td"));
		
		 List<WebElement> edit= driver.findElements(By.xpath("//td//a[@class='btn btn-primary']"));
		 
		 for(WebElement click:edit)
		 {
			 System.out.println(click.isEnabled());
		 }
		
		for(int r =1;r<=table.size();r++)
		{
		   String  fname= driver.findElement(By.xpath("//tr//td["+r+"]")).getText();
		   
		   if(fname.contains("Jason"))
		   {
			   
		   }
		   
		  
		}
		
	}

}
