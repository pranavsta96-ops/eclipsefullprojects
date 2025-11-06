package day38;

import java.io.File;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class EnableExtensionsInRunTime {

	public static void main(String[] args) {
		
		ChromeOptions options = new ChromeOptions();

		// Use a clean filename and valid .crx
		File extension = new File("C:\\Automation\\Essential Files\\AdBlock.crx");
		options.addExtensions(extension);

		// Launch without headless
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://text-compare.com/");
		
		
	}

}
