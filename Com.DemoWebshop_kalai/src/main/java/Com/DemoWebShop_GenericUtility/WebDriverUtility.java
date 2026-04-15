package Com.DemoWebShop_GenericUtility;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

public class WebDriverUtility {
	public void WebPageScreenshot(WebDriver driver) throws IOException {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File(FrameWorkConstants.screenshotpath);
		FileHandler.copy(temp, dest);
	}

	public void WebElementScreenshot(WebElement element) throws IOException {

		File temp = element.getScreenshotAs(OutputType.FILE);
		File dest =new File(FrameWorkConstants.screenshotpath);
		FileHandler.copy(temp, dest);
		
	}
	
	public void JavaScriptScrollToElement(WebDriver driver,WebElement element) {
		
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", element);
		
	}
	public void JavaScriptClick(WebDriver driver, WebElement element) {
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", element);
	}
	public void SelectByVisibleText(WebElement element,String text) {
		
		Select sel = new Select(element);
		sel.selectByVisibleText(text);
	}
	
	public void alertForAccept(WebDriver driver) {
		driver.switchTo().alert().accept();
	}

}
