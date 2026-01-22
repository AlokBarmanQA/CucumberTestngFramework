package utils;

import base.TestBase;
import pageObjects.PageObjectsManager;

public class TestContextSetup {

	//public WebDriver driver;
	public TestBase testBase;
	public GenericUtils genericUtils;
	public String landingPageProductName;
	public PageObjectsManager pageObjectsManager;
	
	public TestContextSetup() {
		testBase = new TestBase();
		genericUtils = new GenericUtils(testBase.WebDriverManager());
		pageObjectsManager = new PageObjectsManager(testBase.WebDriverManager());
	}
}
