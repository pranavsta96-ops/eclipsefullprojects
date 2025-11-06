package STADAssignment_AutomationExercise;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CommonDriverClass {

	
	//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	
	void pause() throws InterruptedException
	{
		Thread.sleep(2000);
	}

	
	
	void launchapplication()
	{
		driver.get("https://automationexercise.com/");
		driver.manage().window().maximize();
		System.out.println("Validation2--Pass");
	}
	
	void homepagevisibility()
	{
		WebElement homepagevisible =driver.findElement(By.xpath("//i[@class='fa fa-home']"));
		if(homepagevisible.isEnabled())
		{
			System.out.println("Validation3--Pass");
		}
		else
		{
			System.out.println("Validation3--Fail");
		}
	}
	
	void loginsubmitbutton() throws InterruptedException
	{
		pause();
		driver.findElement(By.xpath("//a[normalize-space()='Signup / Login']")).click();
		System.out.println("Validation4--Pass");
	}
	
	void logintextvisible() throws InterruptedException
	{
		pause();
		WebElement logintext =driver.findElement(By.xpath("//h2[normalize-space()='Login to your account']"));
		if(logintext.isDisplayed())
		{
			System.out.println("Validation5--Pass");
		}
		else
		{
			System.out.println("Validation5--Fail");
		}
	}
	
	void clickonlogin()
	{
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
	}
	
	void quitbrowser() throws InterruptedException
	{
		pause();
		driver.close();
		
	}
	
	
}
