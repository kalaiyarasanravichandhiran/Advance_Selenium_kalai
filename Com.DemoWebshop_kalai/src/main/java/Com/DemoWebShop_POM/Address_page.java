package Com.DemoWebShop_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Address_page {
	public Address_page(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath = "//input[@value='Delete']")
	private WebElement Deletebtn;
	
	@FindBy(xpath = "//input[@value='Add new']")
	private WebElement AddNewBtn;

	public WebElement getDeletebtn() {
		return Deletebtn;
	}

	public WebElement getAddNewBtn() {
		return AddNewBtn;
	}
	
	

}
