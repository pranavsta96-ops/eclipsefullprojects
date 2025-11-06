package day40;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


//Excel File---> workbook---> sheets--->rows--->cells

public class ReadingDataFromExcel {

	public static void main(String[] args) throws IOException {

   FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"\\testdata\\data.xlsx");  //Read data of excel file 

   XSSFWorkbook workbook = new XSSFWorkbook(file);  //read data from work book
   
   XSSFSheet sheet=workbook.getSheet("Sheet1"); //read the data from sheet 
  // workbook.getSheetAt(0);
   int totalrow =sheet.getLastRowNum();
   int totalcolumn =sheet.getRow(1).getLastCellNum();
   
   System.out.println("Number of rows: - "+totalrow);
   System.out.println("Number of columns: -  "+totalcolumn);
   
   for(int r=0;r<=totalrow;r++)
   {
	 XSSFRow currentrow= sheet.getRow(r);
	   for(int c =0;c<totalcolumn;c++)
	   {
		   XSSFCell cell =currentrow.getCell(c);
		   System.out.print(cell.toString()+"\t");
	   }
	   System.out.println();
   }
   
   workbook.close();
   file.close();
   
   
				
	}

}
