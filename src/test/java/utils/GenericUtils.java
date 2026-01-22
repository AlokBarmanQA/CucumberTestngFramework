package utils;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.WebDriver;

public class GenericUtils {
	
	TestContextSetup testContextSetup;
	public WebDriver driver;
	
	public GenericUtils(WebDriver driver) {
		this.driver=driver;
	}
	
	public void switchToChildWindow() {
	    Set<String> s1 = driver.getWindowHandles();
	    Iterator<String> it = s1.iterator();
	    String parentWindow = it.next();
	    System.out.println(parentWindow);
	    String childWindow = it.next();
	    driver.switchTo().window(childWindow);
	}
	
	public void sleep(long timeInSeconds) {
		try {
			Thread.sleep(timeInSeconds);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
}
