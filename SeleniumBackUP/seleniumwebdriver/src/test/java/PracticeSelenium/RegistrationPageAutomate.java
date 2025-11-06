package PracticeSelenium;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class RegistrationPageAutomate {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoqa.com/automation-practice-form");
		driver.manage().window().maximize();
		
		Actions act = new Actions(driver);
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		driver.findElement(By.xpath("//input[@id='firstName']")).sendKeys("Pranav");
		
		act.keyDown(Keys.TAB).keyUp(Keys.TAB).sendKeys("Singh").perform();
		act.keyDown(Keys.TAB).keyUp(Keys.TAB).sendKeys("pranav.sta96@gmail.com").perform();
		Thread.sleep(2000);
		WebElement maleradio =driver.findElement(By.xpath("//input[@id='gender-radio-1']"));
		js.executeScript("arguments[0].click()", maleradio);		
		Thread.sleep(2000);
		
		WebElement number =driver.findElement(By.xpath("//input[@id='userNumber']"));
		
		js.executeScript("arguments[0].setAttribute('value','7000350658')", number);
		
		js.executeScript("window.scrollBy(0,200)", "");
		
		driver.findElement(By.xpath("//input[@id='dateOfBirthInput']")).click();
		
		WebElement month= driver.findElement(By.xpath("//select[@class='react-datepicker__month-select']"));
		WebElement year = driver.findElement(By.xpath("//select[@class='react-datepicker__year-select']"));
		Select select1 = new Select(month);
		select1.selectByVisibleText("December");
		
		Select select2 = new Select(year);
		select2.selectByVisibleText("1996");
        
		
		
		List <WebElement> date = driver.findElements(By.xpath("//div[@class='react-datepicker__month']//div"));
		for(WebElement pick:date)
		{
			if(pick.getText().equals("31"))
			{
				js.executeScript("arguments[0].click()", pick);
				break;
			}
		}
		
	
		WebElement subjectbox =driver.findElement(By.xpath("//div[@id='subjectsContainer']"));
		js.executeScript("arguments[0].scrollIntoView();", subjectbox);
		Thread.sleep(2000);
		js.executeScript("arguments[0].setAttribute('value','Math')", subjectbox);

		
		
	}

}
