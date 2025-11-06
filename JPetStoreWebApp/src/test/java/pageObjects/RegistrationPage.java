package pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RegistrationPage extends BasePage {

    public RegistrationPage(WebDriver driver) {
        super(driver);
    }

    //  Web Elements
    
    @FindBy(xpath="//h3[normalize-space()='User Information']")
    WebElement displayUserInfo;
    @FindBy(xpath = "//a[normalize-space()='Register Now!']")
    WebElement clcRegisterbtn;

    @FindBy(xpath = "//input[@name=username]")
    WebElement txtUserID;

    @FindBy(xpath = "//input[@name='password']")
    WebElement txtPwd;

    @FindBy(xpath = "//input[@name='repeatedPassword']")
    WebElement txtConfpwd;

    @FindBy(xpath = "//input[@name='account.firstName']")
    WebElement txtFirstName;

    @FindBy(xpath = "//input[@name='account.lastName']")
    WebElement txtLastName;

    @FindBy(xpath = "//input[@name='account.email']")
    WebElement txtEmail;

    @FindBy(xpath = "//input[@name='account.phone']")
    WebElement txtContNum;

    @FindBy(xpath = "//input[@name='account.address1']")
    WebElement txtAdd1;

    @FindBy(xpath = "//input[@name='account.address2']")
    WebElement txtAdd2;

    @FindBy(xpath = "//input[@name='account.city']")
    WebElement txtCityName;

    @FindBy(xpath = "//input[@name='account.state']")
    WebElement txtStateName;

    @FindBy(xpath = "//input[@name='account.zip']")
    WebElement txtZip;

    @FindBy(xpath = "//input[@name='account.country']")
    WebElement txtCountry;

    @FindBy(xpath = "//select[@name='account.languagePreference']")
    WebElement clckLang;

    @FindBy(xpath = "//select[@name='account.favouriteCategoryId']")
    WebElement clckFav;

    @FindBy(xpath = "//input[@name='account.listOption']")
    WebElement clckLst;

    @FindBy(xpath = "//input[@name='account.bannerOption']")
    WebElement clckBnr;

    @FindBy(xpath = "//input[@name='newAccount']")
    WebElement clckSaveAcc;

    //  Action Methods
    
   public String getUserInformation()
    {
	   
		    try {
		        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		        WebElement info = wait.until(ExpectedConditions.visibilityOf(displayUserInfo));
		        return info.getText();
		    }
		    catch (Exception e) {
		        return e.getMessage();
		    }
		}
    	
    
    public void clickRegistrationButton() {
        clcRegisterbtn.click();
    }

    public void setUserID(String uid) {
        txtUserID.sendKeys(uid);
    }

    public void setPassword(String pwd) {
        txtPwd.sendKeys(pwd);
    }

    public void setConfirmPassword(String cpwd) {
        txtConfpwd.sendKeys(cpwd);
    }

    public void setFirstName(String fname) {
        txtFirstName.sendKeys(fname);
    }

    public void setLastName(String lname) {
        txtLastName.sendKeys(lname);
    }

    public void setEmail(String email) {
        txtEmail.sendKeys(email);
    }

    public void setContactNumber(String contact) {
        txtContNum.sendKeys(contact);
    }

    public void setAddress1(String address1) {
        txtAdd1.sendKeys(address1);
    }

    public void setAddress2(String address2) {
        txtAdd2.sendKeys(address2);
    }

    public void setCity(String city) {
        txtCityName.sendKeys(city);
    }

    public void setState(String state) {
        txtStateName.sendKeys(state);
    }

    public void setZip(String zip) {
        txtZip.sendKeys(zip);
    }

    public void setCountry(String country) {
        txtCountry.sendKeys(country);
    }

    public void selectLanguage(String language) {
        Select myLanguage = new Select(clckLang);
        myLanguage.selectByVisibleText(language);
    }

    public void selectFavoriteCategory(String category) {
        Select favCategory = new Select(clckFav);
        favCategory.selectByVisibleText(category);
    }

    public void toggleListOption() {
        clckLst.click();
    }

    public void toggleBannerOption() {
        clckBnr.click();
    }

    public void clickSaveAccount() {
        clckSaveAcc.click();
    }
}