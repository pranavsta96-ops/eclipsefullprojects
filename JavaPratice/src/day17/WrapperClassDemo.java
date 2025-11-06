package day17;

public class WrapperClassDemo {

	public static void main(String[] args) {
		
		//converting primitive type to data to object is also known as auto boxing concept 
		
		//primitive type of data 
		int i = 10; 
		double d = 10.5;
		char c = 'A';
		boolean b = true;
		
		
    	//Object of Integer  
		
		Integer obji = i;
		Double objd =d;
		Character objc = c;
		Boolean objb = b;
		
		System.out.println(obji);
		System.out.println(objd);
		System.out.println(objc);
		System.out.println(objb);
		
		
		//Converting objects to primitive type --- Un boxing 

		
		int intvalue = obji;
		double doublevalue = objd;
		char charvalue = objc;
		boolean boolvalue=objb;
		
		System.out.println(intvalue);
		System.out.println(doublevalue);
		System.out.println(charvalue);
		System.out.println(boolvalue);
		
		
	}
	
	
	

}
