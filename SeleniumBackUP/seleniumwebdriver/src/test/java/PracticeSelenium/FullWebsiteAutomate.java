package PracticeSelenium;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FullWebsiteAutomate {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/#top");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//input[@value='radio1']")).click();
		
		driver.findElement(By.xpath("//input[@id='autocomplete']")).sendKeys("Ind");

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='ui-menu-item-wrapper'][.='India']"))).click();
		
		WebElement dropdown =driver.findElement(By.xpath("//select[@id='dropdown-class-example']"));
		
		Select select = new Select(dropdown);
		select.selectByIndex(3);
		
	    List<WebElement>checkbox =driver.findElements(By.xpath("//input[@type='checkbox']"));
	    
	    for(WebElement checkall:checkbox)
	    {
	    	checkall.click();
	    }
	    
	    driver.findElement(By.xpath("//button[@id='openwindow']")).click();
	    
	   Set<String> windowids0= driver.getWindowHandles();
	   
	   List<String> windowlist = new ArrayList(windowids0);
	   
	   String parentID = windowlist.get(0);
	   String childID = windowlist.get(1);
	   
	   Thread.sleep(3000);
	   driver.switchTo().window(childID).close();
	   
	   driver.switchTo().window(parentID);
	   
	   Thread.sleep(2000);
	   
	  wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@id='opentab']"))).click();
	 
	   Set<String> tab =driver.getWindowHandles();
	  List<String>tablist = new ArrayList(tab);
	  
	  for(String ids:tablist)
	  {
		  String title = driver.switchTo().window(ids).getTitle();
		  
		  if(title.equals("QAClick Academy - A Testing Academy to Learn, Earn and Shine"))
		  {

			  driver.close();
		  }
	  }
	   driver.switchTo().window(parentID);
	   
	   
	   driver.findElement(By.xpath("//input[@id='name']")).sendKeys("Pranav Singh");
	   
	   driver.findElement(By.xpath("//input[@id='confirmbtn']")).click();
	   Thread.sleep(2000);
	   
	  Alert myalert= driver.switchTo().alert();
	  System.out.println("First alert message print: -"+myalert.getText());
	  myalert.accept();
	  
	  Thread.sleep(2000);
	  
	List<WebElement>table= driver.findElements(By.xpath("//table[@name='courses']//td"));
	
	for(int r =1; r<=table.size();r++)
	{
		String coursename =driver.findElement(By.xpath("//table[@name='courses']//td[2]")).getText();
		
		if(coursename.contains("WebSecurity "))
		{
			String author =driver.findElement(By.xpath("//table[@name='courses']//td[1]")).getText();
			System.out.println(author +"\t"+ coursename);
		}
	}
	
	Actions act = new Actions(driver);
	WebElement m1 =driver.findElement(By.xpath("//button[@id='mousehover']"));
	WebElement m2=driver.findElement(By.xpath("//div[@class='mouse-hover-content']//a[text()='Reload']"));
	
	Thread.sleep(3000);
	act.moveToElement(m1).moveToElement(m2).click().perform();
	
	WebElement frame1= driver.findElement(By.xpath("//iframe[@id='courses-iframe']"));
	
	driver.switchTo().frame(frame1);
	
	WebElement text = driver.findElement(By.xpath("//li[text()=' contact@rahulshettyacademy.com']"));
	
    System.out.println("Printed text : - " +text.getText());
    
    JavascriptExecutor js = (JavascriptExecutor) driver;
    
   WebElement featuredcourses= driver.findElement(By.xpath("//h2[normalize-space()='Featured Courses']"));
   
   js.executeScript("arguments[0].scrollIntoView();", featuredcourses ); 
   System.out.println(js.executeScript("return window.pageYOffset;"));
   
   driver.switchTo().defaultContent();
   
   boolean logo =driver.findElement(By.xpath("//img[@class='logoClass']")).isDisplayed();
   System.out.println(logo);
	   
	
	    
	}

}
