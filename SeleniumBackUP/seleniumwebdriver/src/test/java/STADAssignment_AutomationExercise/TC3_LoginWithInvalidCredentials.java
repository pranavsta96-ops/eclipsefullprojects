package STADAssignment_AutomationExercise;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class TC3_LoginWithInvalidCredentials extends CommonDriverClass {
	
 
	WebDriver driver;
	CommonDriverClass obj = new CommonDriverClass();
	
	
	@Test(priority=1)
	void Validation1()
	{
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}
	
	@Test(priority=2)
	void Validation2()
	{
		obj.launchapplication();
	}
	
	@Test(priority=3)
	void Validation3()
	{
		obj.homepagevisibility();
	}
	
	@Test(priority=4)
	void Validation4() throws InterruptedException
	{
		obj.loginsubmitbutton();
	}
	
	@Test(priority=5)
	void Validation5() throws InterruptedException
	{
		obj.logintextvisible();
	}
	
	
	
	@Test(priority=7)
	void Validation7()
	{
		obj.clickonlogin();
		System.out.println("Validation7--Pass");
	}
	
	void Validation8()
	{
		WebElement errormessage =driver.findElement(By.xpath("//p[normalize-space()='Your email or password is incorrect!']"));
		if(errormessage.isDisplayed())
		{
			System.out.println("Validation8--Pass");
		}
		else
		{
			System.out.println("Validation8--Fail");
		}
	}
	
	void Validation9() throws InterruptedException
	{
		obj.quitbrowser();
		System.out.println("Validation9--Pass");
	}
	
	
}
