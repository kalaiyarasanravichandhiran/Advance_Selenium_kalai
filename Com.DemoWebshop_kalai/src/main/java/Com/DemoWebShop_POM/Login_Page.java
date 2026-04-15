package Com.DemoWebShop_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login_Page {
	
	public Login_Page(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
@FindBy(name = "Email")
private WebElement usernametextfield;

@FindBy(id = "Password")
private WebElement passwordtextfield;

@FindBy(xpath = "//input[@value='Log in']")
private WebElement loginbtn;

public WebElement getUsernametextfield() {
	return usernametextfield;
}

public WebElement getPasswordtextfield() {
	return passwordtextfield;
}

public WebElement getLoginbtn() {
	return loginbtn;
}


}
