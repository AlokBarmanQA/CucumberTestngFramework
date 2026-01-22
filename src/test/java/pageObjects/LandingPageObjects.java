package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LandingPageObjects {

	public WebDriver driver;
	
	public LandingPageObjects(WebDriver driver) {
		this.driver=driver;
	}
	
	private By search = By.xpath("//input[@type='search']");
	private By productNameLandingPage = By.cssSelector("h4.product-name");
	private By topDeals = By.linkText("Top Deals");
	
	public void searchItem(String name) {
		driver.findElement(search).sendKeys(name);
	}
	
	public String getProductName() {
		return driver.findElement(productNameLandingPage).getText();
	}
	
	public void selectTopDeals() {
		driver.findElement(topDeals).click();
	}
}
