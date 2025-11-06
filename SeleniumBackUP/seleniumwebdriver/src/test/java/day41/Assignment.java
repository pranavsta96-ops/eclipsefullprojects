package day41;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class Assignment  {

	public static void main(String[] args) throws IOException, InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.cit.com/cit-bank/resources/calculators/certificate-of-deposit-calculator");
		driver.manage().window().maximize();
		
		String path=System.getProperty("user.dir")+"\\testdata\\caldata2.xlsx";
		
		
		WebElement inideposit =driver.findElement(By.xpath("//input[@id='mat-input-0']"));
		WebElement length =driver.findElement(By.xpath("//input[@id='mat-input-1']"));
		WebElement interest =driver.findElement(By.xpath("//input[@id='mat-input-2']"));
		WebElement calbutton =driver.findElement(By.xpath("//button[@id='CIT-chart-submit']"));
		
		int rows =ExcelUtils.getRowCount(path, "Sheet1"); //get count of rows 
		
		System.out.println("Row count is :- "+ " "+ rows);
		
		//Reading data from  excel 
		
		for(int i = 1;i<=rows;i++)
		{
			String initialdepo =ExcelUtils.getCellData(path, "Sheet1", i, 0);
			String roi =ExcelUtils.getCellData(path, "Sheet1", i, 1);
			String month =ExcelUtils.getCellData(path, "Sheet1", i, 2);
			String compounding =ExcelUtils.getCellData(path, "Sheet1", i, 3);
			String expectedtotal=ExcelUtils.getCellData(path, "Sheet1", i, 4);
			
			//passing data 
			inideposit.clear();
			length.clear();
			interest.clear();
			
			Thread.sleep(3000);
			inideposit.sendKeys(initialdepo);
			length.sendKeys(month);
			interest.sendKeys(roi);
			
			WebElement dropdown =driver.findElement(By.xpath("//mat-select[@id='mat-select-0']"));
			dropdown.click();
			
			List<WebElement>options =driver.findElements(By.xpath("//div[@id='mat-select-0-panel']//mat-option"));
			
			for(WebElement option:options)
			{
				  System.out.println(option.getText());
				  
				  if(option.getText().equals("Compounded Monthly"))
				  option.click();	  
				  
			}
			
			calbutton.click();
			
			String actualtotal =driver.findElement(By.xpath("//span[@id='displayTotalValue']")).getText();
			
			System.out.println("Actual total is :"+actualtotal);
			System.out.println("Expected total is:"+expectedtotal);
			
			if(expectedtotal.equals(actualtotal))
			{
				ExcelUtils.setCellData(path, "Sheet1", i, 6, "Pass");
				ExcelUtils.fillGreenColor(path, "Sheet1", i, 6);
			}
			else
			{
				ExcelUtils.setCellData(path, "Sheet1", i, 6, "Fail");
				ExcelUtils.fillRedColor(path, "Sheet1", i, 6);
			}
			
		}
		
		
		System.out.println("Test Execution Completed");
		driver.close();
					
					
	}

	
		
	}


