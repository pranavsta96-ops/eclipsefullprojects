package day19;

import java.io.FileInputStream;
import java.io.IOException;

public class CheckedExceptions {

	public static void main(String[] args) throws IOException {

		System.out.println("program is Started...");
		System.out.println("Program is in progress...");
		
		//Approach-1
		
		/*
		try
		{
			FileInputStream file = new FileInputStream("C:\\file.txt");
		} 
		catch (FileNotFoundException e) 
		{
			e.printStackTrace();
		}
		*/
		
		//Approach-2
		
		FileInputStream file = new FileInputStream("C:\\file.txt");
		
		System.out.println(file.read());
		
	}

}
