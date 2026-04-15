package Com.DemoWebShop_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Home_Page {
public Home_Page(WebDriver driver) {
	PageFactory.initElements(driver, this);
}
	
	@FindBy(partialLinkText = "Log out")
	private WebElement logoutbtn;
	
	@FindBy(partialLinkText = "Addresses")
	private WebElement Addresses;

	public WebElement getLogoutbtn() {
		return logoutbtn;
	}

	public WebElement getAddressesbtn() {
		return Addresses;
	}
	
	
	

}
