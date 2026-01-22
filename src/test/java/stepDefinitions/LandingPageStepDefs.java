package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pageObjects.LandingPageObjects;
import utils.TestContextSetup;

public class LandingPageStepDefs {

	//WebDriver driver;
	public String landingPageProductName;
	//public String offerPageProductName;
	TestContextSetup testContextSetup;
	
	public LandingPageStepDefs(TestContextSetup testContextSetup) {
		this.testContextSetup=testContextSetup;
	}
	
	@Given("user is on GreenCart Landing page")
	public void user_is_on_green_cart_landing_page() {
		testContextSetup.testBase.getApplicationUrl();
	}
	
	@When("user searched with shortname {string} and extracted actual name of product")
	public void user_searched_with_shortname_and_extracted_actual_name_of_product(String shortName) {
		//LandingPageObjects landingPageObjects = new LandingPageObjects(testContextSetup.driver);
		//PageObjectsManager pageObjectsManager = new PageObjectsManager(testContextSetup.driver);
		//pageObjectsManager.getLandingPageObjects().searchItem(shortName);
		LandingPageObjects landingPageObjects = testContextSetup.pageObjectsManager.getLandingPageObjects();
		landingPageObjects.searchItem(shortName);
		//LandingPageObjects landingPageObjects = testContextSetup.pageObjectsManager.getLandingPageObjects();
		//landingPageObjects.searchItem(shortName);
		testContextSetup.genericUtils.sleep(2000);
		//testContextSetup.landingPageProductName = pageObjectsManager.getLandingPageObjects().getProductName().split("-")[0].trim();
		testContextSetup.landingPageProductName = landingPageObjects.getProductName().split("-")[0].trim();
	    System.out.println(testContextSetup.landingPageProductName+" is extract from Home page");
	}
	
	@When("user clicks on Top Deals link in Landing page")
	public void user_clicks_on_top_deals_link_in_landing_page() {
		//LandingPageObjects landingPageObjects = new LandingPageObjects(testContextSetup.driver);
		//PageObjectsManager pageObjectsManager = new PageObjectsManager(testContextSetup.driver);
		//pageObjectsManager.getLandingPageObjects().selectTopDeals();
		LandingPageObjects landingPageObjects = testContextSetup.pageObjectsManager.getLandingPageObjects();
		landingPageObjects.selectTopDeals();
	}
	
	
}
