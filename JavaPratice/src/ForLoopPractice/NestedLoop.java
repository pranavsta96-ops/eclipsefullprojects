package ForLoopPractice;

import javax.swing.plaf.synth.SynthOptionPaneUI;

public class NestedLoop {

	public static void main(String[] args) {
		
		System.out.println("Print table of 1: ");
		for(int i=1;i<=10;i++)
		{
		
			System.out.println("1X" +i+ "="+ (1*i));
		}
		
		System.out.println("Print table of 2:");
		for(int j=1;j<=10;j++)
		{
			System.out.println("2X"+j+"="+(2*j));
		}
		
		System.out.println("Print table of 3:");
		
		for(int k=1;k<=10;k++)
		{
			System.out.println("3X"+k+"="+(3*k));
		}
		
		
		
		
		
		
		
		
		
		
	}
}