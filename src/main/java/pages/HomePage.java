package pages;

import java.util.List;
import java.time.Duration;
import java.util.NoSuchElementException;

import javax.xml.xpath.XPath;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import Utils.waitUtils;


public class HomePage {

	private WebDriver driver;

	public HomePage(WebDriver driver) {
		this.driver=driver;
	}

	private By iframeCloseButton  = By.xpath("//button[@class='btn btn-primary']");
	private By OriginLocation = By.xpath("//p-autocomplete[@formcontrolname='origin']//input");
	private By SelectFromLocation = By.xpath("//li[@role='option']//span[contains(.,'ERNAKULAM JN - ERS')]");
	private By ToLocation = By.xpath("//p-autocomplete[@id='destination']");


	public boolean isIframeClosed() {
		try {
			return driver.findElement(iframeCloseButton).isDisplayed();
		} catch (Exception e) {
			return true;
		}
	}

	public void selectFromLocation(String city) {

	    driver.findElement(iframeCloseButton).click();

	    WebElement from = driver.findElement(OriginLocation);
	    from.click();
	    from.clear();
	    from.sendKeys(city);

	    from.sendKeys(Keys.ARROW_DOWN);
	    from.sendKeys(Keys.ENTER);
	}

	public String getVlaueFromLocation() {
		String al =	driver.findElement(OriginLocation).getAttribute("value");
		return al;
	}
	
	
	
	public void selectToLocation(String toLocation) {
		WebElement DestiationLoc = driver.findElement(ToLocation);
		DestiationLoc.clear();
		DestiationLoc.click();
		DestiationLoc.sendKeys(toLocation);
		DestiationLoc.sendKeys(Keys.ARROW_DOWN);
		DestiationLoc.sendKeys(Keys.ENTER);
	}
	
	public String VerifyTolocation() {
		String ActualToLocation =driver.findElement(ToLocation).getAttribute("value");
		return ActualToLocation;
	}

}

