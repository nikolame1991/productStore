package productStore;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class HomePageClass {
	WebDriver driver; // WebDriver instance
	WebDriverWait wait; // Explicit wait for synchronization

	// ----------- Locators for Login elements -----------
	@FindBy(css = "#login2")
	WebElement clickLoginLink;

	@FindBy(css = "#logInModal > div > div")
	WebElement logInModal;

	@FindBy(css = "#loginusername")
	WebElement inputUserName;

	@FindBy(css = "#loginpassword")
	WebElement inputPassword;

	@FindBy(css = "#logInModal > div > div > div.modal-footer > button.btn.btn-primary")
	WebElement clickLogin;

	@FindBy(css = "#logInModal > div > div > div.modal-footer > button.btn.btn-secondary")
	WebElement clickLoginClose;

	// ----------- Locators for Contact form -----------
	@FindBy(css = "#navbarExample > ul > li:nth-child(2) > a")
	WebElement clickLinkContact;

	@FindBy(css = "#recipient-email")
	WebElement inputFieldContactEmail;

	@FindBy(css = "#recipient-name")
	WebElement inputFieldContactName;

	@FindBy(css = "#message-text")
	WebElement inputFieldContactMessage;

	@FindBy(css = "#exampleModal > div > div > div.modal-footer > button.btn.btn-primary")
	WebElement clickButtonSendMessage;

	// ----------- Locators for Product Section -----------
	@FindBy(css = "#tbodyid > div:nth-child(1) > div > div > h4 > a")
	WebElement clickFirstSection;

	@FindBy(css = "#imgp > div > img")
	WebElement imgDisplayd;

	@FindBy(css = "#tbodyid > h2")
	WebElement headerTextDisplayd;

	@FindBy(css = "#more-information > p")
	WebElement longTextDisplay;

	@FindBy(css = "#tbodyid > div.row > div > a")
	WebElement clickButtonCart;

	@FindBy(css = "#cartur")
	WebElement clickLinkCart;

	// ----------- Locators for Place Order form -----------
	@FindBy(css = "#page-wrapper > div > div.col-lg-1 > button")
	WebElement clickButtonPlaceOrder;

	@FindBy(css = "#name")
	WebElement inputFieldNamePlaceOrder;

	@FindBy(css = "#country")
	WebElement inputFieldCountryPlaceOrder;

	@FindBy(css = "#city")
	WebElement inputFieldCityPlaceOrder;

	@FindBy(css = "#card")
	WebElement inputFieldCardPlaceOrder;

	@FindBy(css = "#month")
	WebElement inputFieldMonth;

	@FindBy(css = "#year")
	WebElement inputFieldYear;

	@FindBy(css = "#orderModal > div > div > div.modal-footer > button.btn.btn-primary")
	WebElement clickButtonPurchase;

	// ----------- Locators for Sweet Alert pop-up -----------
	@FindBy(css = "body > div.sweet-alert.showSweetAlert.visible")
	WebElement sweetAlertBox;

	@FindBy(css = "body > div.sweet-alert.showSweetAlert.visible > h2")
	WebElement alertTitle;

	@FindBy(css = "body > div.sweet-alert.showSweetAlert.visible p")
	WebElement alertText;

	@FindBy(css = "body > div.sweet-alert.showSweetAlert.visible > div.sa-button-container > div > button")
	WebElement clickButtonOK;

	// Constructor to initialize driver, PageFactory and wait
	public HomePageClass(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	// ----------- Login Methods -----------
	public void loginClick() {
		wait.until(ExpectedConditions.elementToBeClickable(clickLoginLink)).click();
	}

	public boolean modalLogin() {
		return wait.until(ExpectedConditions.visibilityOf(logInModal)).isDisplayed();
	}

	public void usernameLogin(String username) {
		inputUserName.sendKeys(username);
		inputUserName.click();
	}

	public void passwordLogin(String password) {
		inputPassword.sendKeys(password);
		inputPassword.click();
	}

	public void buttonLog() {
		wait.until(ExpectedConditions.elementToBeClickable(clickLogin)).click();
	}

	public void buttonCloseLogin() {
		wait.until(ExpectedConditions.elementToBeClickable(clickLoginClose)).click();
	}

	// ----------- Contact Methods -----------
	public void contactClick() {
		wait.until(ExpectedConditions.elementToBeClickable(clickLinkContact)).click();
	}

	public void contactEmailLogin(String userEmail) {
		wait.until(ExpectedConditions.visibilityOf(inputFieldContactEmail));
		inputFieldContactEmail.click();
		inputFieldContactEmail.clear();
		inputFieldContactEmail.sendKeys(userEmail);
	}

	public void contactUserLogin(String username) {
		wait.until(ExpectedConditions.visibilityOf(inputFieldContactName));
		inputFieldContactName.click();
		inputFieldContactName.clear();
		inputFieldContactName.sendKeys(username);
	}

	public void contactMessageLogin(String message) {
		wait.until(ExpectedConditions.visibilityOf(inputFieldContactMessage));
		inputFieldContactMessage.click();
		inputFieldContactMessage.clear();
		inputFieldContactMessage.sendKeys(message);
	}

	public void buttonClickMessageSend() {
		wait.until(ExpectedConditions.elementToBeClickable(clickButtonSendMessage)).click();
	}

	// Handles JavaScript alerts
	public void acceptAlert() {
		wait.until(ExpectedConditions.alertIsPresent());
		Alert alert = driver.switchTo().alert();
		System.out.println("Alert text: " + alert.getText());
		alert.accept();
	}

	// ----------- Product Section Methods -----------
	public void firstSectionClick() {
		wait.until(ExpectedConditions.elementToBeClickable(clickFirstSection)).click();
	}

	public boolean isImgVisible() {
		wait.until(ExpectedConditions.visibilityOf(imgDisplayd));
		return imgDisplayd.isDisplayed();
	}

	public void textHeaderDisplayd() {
		WebElement textMainFirstHeader = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#tbodyid > h2")));
		String actualTextMain = textMainFirstHeader.getText();
		String expectedTextMain = "Samsung galaxy s6";
		Assert.assertEquals(actualTextMain, expectedTextMain, "Header text does not match");
	}

	public void textLongDisplayd() {
		WebElement textLongCheck = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#more-information > p")));
		String actualLongText = textLongCheck.getText();
		String expectedLongText = "The Samsung Galaxy S6";
		Assert.assertTrue(actualLongText.contains(expectedLongText), "Long description does not match");
	}

	public void checkButtonClick() {
		wait.until(ExpectedConditions.elementToBeClickable(clickButtonCart)).click();
	}

	public void linkCartClick() {
		wait.until(ExpectedConditions.elementToBeClickable(clickLinkCart)).click();
	}

	// ----------- Place Order Methods -----------
	public void buttonClickPlaceOrder() {
		wait.until(ExpectedConditions.elementToBeClickable(clickButtonPlaceOrder)).click();
	}

	public void nameOrderPlace(String firstName) {
		wait.until(ExpectedConditions.visibilityOf(inputFieldNamePlaceOrder));
		inputFieldNamePlaceOrder.click();
		inputFieldNamePlaceOrder.sendKeys(firstName);
		inputFieldNamePlaceOrder.click();
	}

	public void countryORderPlace(String countryName) {
		wait.until(ExpectedConditions.visibilityOf(inputFieldCountryPlaceOrder));
		inputFieldCountryPlaceOrder.click();
		inputFieldCountryPlaceOrder.sendKeys(countryName);
		inputFieldCountryPlaceOrder.click();
	}

	public void cityName(String cityName) {
		wait.until(ExpectedConditions.visibilityOf(inputFieldCityPlaceOrder));
		inputFieldCityPlaceOrder.click();
		inputFieldCityPlaceOrder.sendKeys(cityName);
		inputFieldCityPlaceOrder.click();
	}

	public void cardField(String card) {
		wait.until(ExpectedConditions.visibilityOf(inputFieldCardPlaceOrder));
		inputFieldCardPlaceOrder.click();
		inputFieldCardPlaceOrder.sendKeys(card);
		inputFieldCardPlaceOrder.click();
	}

	public void monthField(String month) {
		wait.until(ExpectedConditions.visibilityOf(inputFieldMonth));
		inputFieldMonth.click();
		inputFieldMonth.sendKeys(month);
		inputFieldMonth.click();
	}

	public void yearField(String year) {
		wait.until(ExpectedConditions.visibilityOf(inputFieldYear));
		inputFieldYear.click();
		inputFieldYear.sendKeys(year);
		inputFieldYear.click();
	}

	public void buttonClickPurchar() {
		wait.until(ExpectedConditions.elementToBeClickable(clickButtonPurchase)).click();
	}

	// ----------- Sweet Alert Methods -----------
	public boolean isAlertDisplayed() {
		wait.until(ExpectedConditions.visibilityOf(sweetAlertBox));
		return sweetAlertBox.isDisplayed();
	}

	public boolean isAlertTitleDisplayed() {
		wait.until(ExpectedConditions.visibilityOf(alertTitle));
		return alertTitle.isDisplayed();
	}

	public boolean isAlertTextDisplayed() {
		wait.until(ExpectedConditions.visibilityOf(alertText));
		return alertText.isDisplayed();
	}

	public void okButton() {
		wait.until(ExpectedConditions.elementToBeClickable(clickButtonOK)).click();
	}
}