package stepDefinitions;

import org.testng.Assert;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.OfferPageObjects;
import utils.TestContextSetup;

public class OfferPageStepDefs {
	
	TestContextSetup testContextSetup;
	public String offerPageProductName;
	
	public OfferPageStepDefs(TestContextSetup testContextSetup) {
		this.testContextSetup=testContextSetup;
	}
	@When("user searched for {string} shortname in offers page")
	public void user_searched_for_shortname_in_offers_page(String shortName) {
		//If already switched to offere page -> skip
		//CommonUtils commonUtils = new CommonUtils(testContextSetup);
		
		String offerPageUrl=testContextSetup.testBase.getCurrentPageUrl();
		if(!offerPageUrl.equalsIgnoreCase("https://rahulshettyacademy.com/seleniumPractise/#/offers")) {
			testContextSetup.genericUtils.switchToChildWindow();
		}
		//OfferPageObjects offerPageObjects = new OfferPageObjects(testContextSetup.driver);
		//PageObjectsManager pageObjectsManager = new PageObjectsManager(testContextSetup.driver);
		//pageObjectsManager.getOfferPageObjects().searchItem(shortName);
		OfferPageObjects offerPageObjects = testContextSetup.pageObjectsManager.getOfferPageObjects();
		offerPageObjects.searchItem(shortName);
		testContextSetup.genericUtils.sleep(2000);
	    offerPageProductName = offerPageObjects.getProductNameInOfferPage();
		//offerPageProductName = pageObjectsManager.getOfferPageObjects().getProductNameInOfferPage();
	}
	@Then("validate product name in offers page matches with Landing page")
	public void validate_product_name_in_offers_page_matches_with_landing_page() {
		System.out.println(testContextSetup.landingPageProductName);
		System.out.println(offerPageProductName);
	    Assert.assertEquals(testContextSetup.landingPageProductName, offerPageProductName);
	}
	
}
