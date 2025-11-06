package STADAssignment_AutomationExercise;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TC4_LogoutUser extends CommonDriverClass{
	WebDriver driver;
	CommonDriverClass obj = new CommonDriverClass();
	
	@Test(priority=1)
	void Validation1()
	{
		driver=new ChromeDriver();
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
	
	@Test(priority=6)
	void Validation6()
	{	
		driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys("pranav2@yopmail.com");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("Abcd@1234");
		System.out.println("Validation6--Pass");

		
		
	}
		
	

}
