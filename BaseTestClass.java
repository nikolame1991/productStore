package productStore;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class BaseTestClass {
	WebDriver driver; // WebDriver instance
	HomePageClass productStorePage; // Page Object for HomePage
	TestData productStoreTest; // Test data provider class

	@BeforeTest
	public void initaliation() {
		// Launch Chrome browser
		driver = new ChromeDriver();
		driver.manage().window().maximize();

		// Initialize Page Object and Test Data
		productStorePage = new HomePageClass(driver);
		productStoreTest = new TestData();
	}

	@AfterTest
	public void closeDriver() {
		// Quit browser after all tests
		driver.quit();
	}
}