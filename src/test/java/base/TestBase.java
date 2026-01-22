package base;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class TestBase {

	public WebDriver driver;
	private String url;

	public WebDriver WebDriverManager() {
		
		FileInputStream fis;
		Properties prop = null;
		try {
			fis = new FileInputStream(System.getProperty("user.dir")+"/src/test/resources/application.properties");
			prop = new Properties();
			prop.load(fis);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		String browser = prop.getProperty("browser");
		url = prop.getProperty("QAUrl");
		
		if (driver == null) {
			if(browser.equalsIgnoreCase("chrome")) {
				driver = new ChromeDriver();
			}
			else if(browser.equalsIgnoreCase("firefox")) {
				driver = new FirefoxDriver();
			}
			else if(browser.equalsIgnoreCase("edge")) {
				driver = new EdgeDriver();
			}
			else {
				driver = new SafariDriver();
			}
		}
		return driver;
	}

	public void getApplicationUrl() {
		driver.get(url);
	}

	public String getCurrentPageUrl() {
		return driver.getCurrentUrl();
	}

}
