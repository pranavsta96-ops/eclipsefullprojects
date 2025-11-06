package day42;

import org.testng.annotations.Test;

/*Test Case
 * (1) Opening the application 
 * (2) Login to application 
 * (3) Logout from application
 */


public class FirstTestCase {

	@Test(priority=1)
	void openapp()
	{
		System.out.println("Opening application...");
	}
	
	@Test(priority=2)
	void login()
	{
		System.out.println("Login to application....");
	}
	
	@Test(priority=3)
	void logout()
	{
		System.out.println("Logout from application....");
	}
	
	
}
