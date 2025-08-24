package productStore;

import org.testng.annotations.DataProvider;

public class TestData extends BaseTestClass {
	// Static test data
	public String correctUserOrder = "Nikola";
	public String correctCountryOrder = "Serbia";
	public String correctCityOrder = "Novi Sad";
	public String correctCardOrder = "654654654656466";
	public String correctMonthOrder = "July";
	public String correctYearOrder = "2025";

	// DataProvider for TestNG (provides test data for @Test)
	@DataProvider(name = "loginOrderTest")
	public Object[][] loginOrderTest() {
		return new Object[][] { { "Nikola", "Serbia", "Novi Sad", "654654654656466", "July", "2025" } };
	}
}