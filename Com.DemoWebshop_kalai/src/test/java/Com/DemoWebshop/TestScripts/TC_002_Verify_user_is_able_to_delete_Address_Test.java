package Com.DemoWebshop.TestScripts;

import java.io.IOException;

import org.testng.annotations.Test;

import Com.DemoWebShop_GenericUtility.BaseTest;
import Com.DemoWebShop_POM.Address_page;



public class TC_002_Verify_user_is_able_to_delete_Address_Test extends BaseTest {
	@Test
	public void deleteAddress() throws InterruptedException, IOException {
		System.out.println("Delete Address");
		Thread.sleep(2000);
		webDriverUtility.JavaScriptScrollToElement(driver, homepage.getAddressesbtn());
		homepage.getAddressesbtn().click();
		Address_page addressPage =new Address_page(driver);
	addressPage.getDeletebtn().click();
	Thread.sleep(2000);
	webDriverUtility.alertForAccept(driver);
	Thread.sleep(3000);
	webDriverUtility.WebPageScreenshot(driver);
	}

}
