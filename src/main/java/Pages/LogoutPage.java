package Pages;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class LogoutPage {
	
WebDriver driver;
By iconLogout=By.className("oxd-userdropdown-icon");
By logout=By.cssSelector("a[href='/web/index.php/auth/logout']");
public LogoutPage(WebDriver driver) {
this.driver=driver;	
}
public void logout() {
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	wait.until(ExpectedConditions.elementToBeClickable(iconLogout)).click();
	wait.until(ExpectedConditions.elementToBeClickable(logout)).click();
}
public void assertLogout() {
	String expectedURL="https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
	String actualURL=driver.getCurrentUrl();
	Assert.assertEquals(expectedURL, actualURL);
	System.out.println("logout success");
}
}
