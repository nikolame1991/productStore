package productStore;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HomaPageClassLogTest extends BaseTestClass {

	// Navigate to homepage before each test
	@BeforeMethod
	public void navigation() {
		driver.navigate().to("https://www.demoblaze.com/index.html");
	}

	// Clear cookies after each test
	@AfterMethod
	public void deleteCookies() {
		driver.manage().deleteAllCookies();
	}

	@Test
	public void logtest() {
		// Login workflow test
		productStorePage.loginClick();
		productStorePage.modalLogin();
		productStorePage.usernameLogin("test123");
		productStorePage.passwordLogin("test123");
		productStorePage.buttonLog();
		productStorePage.buttonCloseLogin();
	}

	@Test
	public void contactTest() {
		// Contact form test
		productStorePage.contactClick();
		productStorePage.contactEmailLogin("brucewaynebatman1901@gmail.com");
		productStorePage.contactUserLogin("bruce");
		productStorePage.contactMessageLogin("asdadadadasdasdadasd");
		productStorePage.buttonClickMessageSend();
		productStorePage.acceptAlert();
	}

	@Test(dataProvider = "loginOrderTest", dataProviderClass = TestData.class)
	public void testFirstSection(String firstName, String countryName, String cityName, String card, String month,
			String year) {

		// Navigate to product section
		productStorePage.firstSectionClick();
		productStorePage.isImgVisible();
		productStorePage.textHeaderDisplayd();
		productStorePage.textLongDisplayd();
		productStorePage.checkButtonClick();
		productStorePage.acceptAlert();

		// Go to cart
		productStorePage.linkCartClick();

		// Fill order form
		productStorePage.buttonClickPlaceOrder();
		productStorePage.nameOrderPlace(productStoreTest.correctUserOrder);
		productStorePage.countryORderPlace(productStoreTest.correctCountryOrder);
		productStorePage.cityName(productStoreTest.correctCityOrder);
		productStorePage.cardField(productStoreTest.correctCardOrder);
		productStorePage.monthField(productStoreTest.correctMonthOrder);
		productStorePage.yearField(productStoreTest.correctYearOrder);

		// Confirm purchase
		productStorePage.buttonClickPurchar();

		// Validate Sweet Alert
		Assert.assertTrue(productStorePage.isAlertDisplayed(), "Sweet alert is not displayed!");
		Assert.assertTrue(productStorePage.isAlertTitleDisplayed(), "Alert title is missing!");
		Assert.assertTrue(productStorePage.isAlertTextDisplayed(), "Alert text is missing!");

		productStorePage.okButton();
	}
}