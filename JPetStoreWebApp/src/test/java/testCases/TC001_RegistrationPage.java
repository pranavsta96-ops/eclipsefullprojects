package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.RegistrationPage;
import testBase.BaseClass;

public class TC001_RegistrationPage extends BaseClass {

	@Test
	
	public void verifyAccountRegistration() throws InterruptedException
	{
		logger.info("***TC001_RegistrationPage Started***");
		HomePage hp = new HomePage(driver);
		hp.clickSignInButton();
		
		RegistrationPage rp = new RegistrationPage(driver);
		Thread.sleep(3000);
		/*String confirmmsg = rp.getUserInformation();
		Assert.assertEquals(confirmmsg, "User Information"); */
		
		rp.clickRegistrationButton();
		logger.info("Verify User Information");
		String confirmmsg = rp.getUserInformation();
		Assert.assertEquals(confirmmsg, "User Information"); 
		
		
		//rp.setUserID(randomUserName().toUpperCase());
		
		String password = randomPassword();
		rp.setPassword(password);
		rp.setConfirmPassword(password);
		
		logger.info("Verify Account Information");
		rp.setFirstName(randomText().toUpperCase());
		rp.setLastName(randomText().toUpperCase());
		rp.setEmail("P"+randomUserName().toLowerCase()+"@yopmail.com");
		rp.setContactNumber(randomNumber());
		rp.setAddress1(randomText());
		rp.setAddress2(randomText());
		rp.setCity(randomText());
		rp.setState(randomText());
		rp.setZip("123456");
		rp.setCountry("randomText()");
		
		logger.info("Verify Profile Information");
		rp.selectLanguage("english");
		rp.selectFavoriteCategory("DOGS");
		rp.toggleListOption();
		rp.toggleBannerOption();
		rp.clickSaveAccount();
		
		logger.info("***TC001_RegistrationPage Finised***");
	}
}
