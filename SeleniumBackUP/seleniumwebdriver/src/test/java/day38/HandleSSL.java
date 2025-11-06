package day38;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HandleSSL {

	public static void main(String[] args) throws InterruptedException {

		ChromeOptions options = new ChromeOptions();
		options.setAcceptInsecureCerts(true);  //this will accept ssl certificate 
		
		WebDriver driver = new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://expired.badssl.com/");
		driver.manage().window().maximize();
		
	   String title=driver.getTitle();
	   System.out.println(title);
	   
	   Thread.sleep(5000);
	   
	   driver.quit();
	
	}

}
