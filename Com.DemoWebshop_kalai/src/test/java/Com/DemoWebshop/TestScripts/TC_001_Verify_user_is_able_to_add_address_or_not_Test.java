package Com.DemoWebshop.TestScripts;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import Com.DemoWebShop_GenericUtility.BaseTest;
import Com.DemoWebShop_POM.Add_New_Address;
import Com.DemoWebShop_POM.Address_page;

public class TC_001_Verify_user_is_able_to_add_address_or_not_Test extends BaseTest {
	@Test
	public void addAddress() throws EncryptedDocumentException, IOException, InterruptedException {
		webDriverUtility.JavaScriptScrollToElement(driver, homepage.getAddressesbtn());
		homepage.getAddressesbtn().click();
		Address_page addresspage = new Address_page(driver);
		webDriverUtility.JavaScriptScrollToElement(driver, addresspage.getAddNewBtn());
		addresspage.getAddNewBtn().click();
System.out.println("ADD ADDRESS");
		Add_New_Address addNewAddress = new Add_New_Address(driver);
		addNewAddress.getFirstnametextfield().sendKeys(fileutility.readDataFromExcelFile("sheet1", 1, 0));
		addNewAddress.getLastnametextfield().sendKeys(fileutility.readDataFromExcelFile("sheet1", 1, 1));
		addNewAddress.getEmailTextField().sendKeys(fileutility.readDataFromExcelFile("sheet1", 1, 2));

		webDriverUtility.SelectByVisibleText(addNewAddress.getCountrydropdown(),
				fileutility.readDataFromExcelFile("sheet1", 1, 3));

		// addNewAddress.getCountrydropdown().sendKeys(fileutility.readDataFromExcelFile("sheet1",
		// 1, 3));
		addNewAddress.getCity().sendKeys(fileutility.readDataFromExcelFile("sheet1", 1, 4));
		addNewAddress.getAddress1textfield().sendKeys(fileutility.readDataFromExcelFile("sheet1", 1, 5));
		addNewAddress.getZipcodetextfield().sendKeys(fileutility.readDataFromExcelFile("sheet1", 1, 6));
		addNewAddress.getPhonenumberTextfield().sendKeys(fileutility.readDataFromExcelFile("sheet1", 1, 7));
		addNewAddress.getSavebtn().click();

		Thread.sleep(2000);
		webDriverUtility.WebPageScreenshot(driver);

	}
}