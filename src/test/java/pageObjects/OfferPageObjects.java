package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OfferPageObjects {

	public WebDriver driver;
	
	public OfferPageObjects(WebDriver driver) {
		this.driver=driver;
	}
	
	//Locators
	private By search = By.xpath("//input[@type='search']");
	private By productNameOfferPage = By.cssSelector("tr td:nth-child(1)");
	
	//Actions
	public void searchItem(String name) {
		driver.findElement(search).sendKeys(name);
	}
	
	public String getProductNameInOfferPage() {
		return driver.findElement(productNameOfferPage).getText();
	}
    
}
