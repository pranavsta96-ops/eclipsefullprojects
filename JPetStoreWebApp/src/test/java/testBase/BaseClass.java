package testBase;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.apache.logging.log4j.LogManager;//log4j
import org.apache.logging.log4j.Logger;   //log4j


public class BaseClass {

	public WebDriver driver;
	public Logger logger;
	public Properties p;
	@BeforeClass
	@Parameters({"os", "browser"})
	public void Setup(String os, String br) throws 
IOException
	{
		FileReader file = new FileReader(".//src//test//resources//config.properties");
		p= new Properties();
		p.load(file);  //read properties file
		
		logger= LogManager.getLogger(this.getClass());  //read logger 
		
		switch(br.toLowerCase())
		{
		case "chrome": driver= new ChromeDriver(); break;
		case "edge": driver = new EdgeDriver(); break;
		default: System.out.println("N Matching Browser");
		return;
		}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(p.getProperty("appURL"));
		driver.manage().window().maximize();
		
	}
	
	@AfterClass
	public void tearDown()
	{
		driver.close();
	}
	
	public String randomText()
	{
		String randomtxt =RandomStringUtils.insecure().nextAlphabetic(7);
		return(randomtxt);
	}
	
	public String randomUserName()
	{
		String generartedAlp =RandomStringUtils.insecure().nextAlphabetic(5);
		String generatedNum =RandomStringUtils.insecure().nextAlphanumeric(3);
		return(generartedAlp+generatedNum);
	}
	

	
	public String randomPassword()
	{
		String generatedAlp=RandomStringUtils.insecure().nextAlphabetic(4);
		String generatedNum =RandomStringUtils.insecure().nextAlphanumeric(4);
		return(generatedAlp+"@"+generatedNum);
	}
	
	public String randomNumber()
	{
		String generatedNum=RandomStringUtils.insecure().nextNumeric(10);
		return(generatedNum);
	}
	
}
