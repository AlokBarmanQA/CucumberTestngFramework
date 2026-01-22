package pageObjects;

import org.openqa.selenium.WebDriver;

public class PageObjectsManager {

	public WebDriver driver;
	public LandingPageObjects landingPageObjects;
	public OfferPageObjects offerPageObjects;
	
	public PageObjectsManager(WebDriver driver) {
		this.driver = driver;
	}
	
	public LandingPageObjects getLandingPageObjects() {
		landingPageObjects = new LandingPageObjects(driver);
		return landingPageObjects;
	}
	
	public OfferPageObjects getOfferPageObjects() {
		offerPageObjects = new OfferPageObjects(driver);
		return offerPageObjects;
	}
}
