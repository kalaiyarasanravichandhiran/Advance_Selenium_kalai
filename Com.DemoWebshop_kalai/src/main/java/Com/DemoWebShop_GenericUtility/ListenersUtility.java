package Com.DemoWebShop_GenericUtility;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ListenersUtility implements ITestListener{
	
WebDriver driver;
@Override
	public void onTestFailure(ITestResult result) {
		// TODO Auto-generated method stub
	TakesScreenshot ts=(TakesScreenshot) BaseTest.sdriver;
	File temp = ts.getScreenshotAs(OutputType.FILE);
	File dest = new File(FrameWorkConstants.ListenersScreenshotpath);
	try {
		FileHandler.copy(temp, dest);
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	}


/*@Override
public void onTestFailure(ITestResult result) {
	TakesScreenshot ts=(TakesScreenshot) driver;
	File temp = ts.getScreenshotAs(OutputType.FILE);
	File dest = new File("");
	try {
		FileHandler.copy(temp, dest);
	}catch(IOException e) {
		//TODO Auto-generate catch block
		e.printStackTrace();
		
	}
	 
	
	
}*/


}
