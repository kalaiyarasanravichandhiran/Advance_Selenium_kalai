package Com.DemoWebShop_GenericUtility;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import Com.DemoWebShop_POM.Home_Page;
import Com.DemoWebShop_POM.Login_Page;
import Com.DemoWebShop_POM.Wecome_Page;

public class BaseTest {

	public WebDriver driver;
	public static WebDriver sdriver;
	public FileUtility fileutility = new FileUtility(); // object creation for fileUtility to call

	public ExtentSparkReporter spark ;
	public ExtentReports reports;
	public ExtentTest test;

	public Wecome_Page welcomePage = new Wecome_Page(driver);
	public Login_Page loginpage = new Login_Page(driver);
	public Home_Page homepage = new Home_Page(driver);
public WebDriverUtility webDriverUtility=new WebDriverUtility();
	@BeforeSuite
	public void bs() {
		System.out.println("@Beforesuit  Database connected");

	}

	@BeforeTest
	public void bt() {
		System.out.println("@BeforeTest  Reportes started");

		spark = new ExtentSparkReporter(FrameWorkConstants.reportspath);
		reports = new ExtentReports();
		reports.attachReporter(spark);
		test = reports.createTest("Address Module");
	}

	@BeforeClass
	public void bc() throws IOException {
		System.out.println("@BeforeClass  Browser launch");

		
		
		String browser = fileutility.readDataFromPropertyFile("browserName");// Take the browser from property file
		String url = fileutility.readDataFromPropertyFile("baseUrl"); // take the URL from property file
//String browser = System.getProperty("browserName");
//String url = System.getProperty("baseUrl");

		if (browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if (browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		} else if (browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		} else {
			System.out.println("Enter the correct browser");
		}

		sdriver = driver;
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(url);

	}

	@BeforeMethod
	public void bm() throws IOException {
		System.out.println("@BeforeMethod Login");
		welcomePage = new Wecome_Page(driver);
		welcomePage.getLoginBtn().click();

		loginpage = new Login_Page(driver);
		loginpage.getUsernametextfield().sendKeys(fileutility.readDataFromPropertyFile("emailID"));
		loginpage.getPasswordtextfield().sendKeys(fileutility.readDataFromPropertyFile("password"));
		loginpage.getLoginbtn().click();

		homepage = new Home_Page(driver);

	}

	@AfterMethod
	public void am() {
		System.out.println("@AfterMethod Logout");
	}

	@AfterClass
	public void ac() throws InterruptedException {
		System.out.println("@AfterClass Browser closed");
		Thread.sleep(3000);
		driver.quit();
	}

	@AfterTest
	public void at() {
		System.out.println("@AfterTest Report ended");
	}

	@AfterSuite
	public void as() {
		System.out.println("@AfterMethod Report Ended");
	}

}