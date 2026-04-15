package Com.DemoWebShop_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Add_New_Address {
	public Add_New_Address(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="Address_FirstName")
	private WebElement Firstnametextfield;
	
	@FindBy(id = "Address_LastName")
	private WebElement Lastnametextfield;
	
	@FindBy(name = "Address.Email")
	private WebElement EmailTextField;
	
	@FindBy(id="Address_CountryId")
	private WebElement countrydropdown;
	
	@FindBy(xpath = "//input[@name='Address.City']")
	private WebElement City;
	
	@FindBy(xpath="//input[@id='Address_Address1']")
	private WebElement Address1textfield;
	
	public WebElement getAddress1textfield() {
		return Address1textfield;
	}

	@FindBy(xpath = "//input[@id='Address_ZipPostalCode']")
	private WebElement Zipcodetextfield;
	
	@FindBy(id = "Address_PhoneNumber")
    private WebElement PhonenumberTextfield;
	
	@FindBy(xpath = "//input[@value='Save']")
	private WebElement savebtn;

	public WebElement getSavebtn() {
		return savebtn;
	}

	public WebElement getFirstnametextfield() {
		return Firstnametextfield;
	}

	public WebElement getLastnametextfield() {
		return Lastnametextfield;
	}

	public WebElement getEmailTextField() {
		return EmailTextField;
	}

	public WebElement getCountrydropdown() {
		return countrydropdown;
	}

	public WebElement getCity() {
		return City;
	}

	public WebElement getZipcodetextfield() {
		return Zipcodetextfield;
	}

	public WebElement getPhonenumberTextfield() {
		return PhonenumberTextfield;
	}
	
	
	
}
