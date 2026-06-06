package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CancelDeleteUser {
WebDriver driver;
WebDriverWait wait;
By linkAdmin=By.xpath("//span[normalize-space()='Admin']");
By usernameHeader = By.xpath("//div[@role='columnheader' and contains(.,'Username')]");
//By btnDelete = By.xpath("//button[contains(@class,'oxd-icon-button')]//i[contains(@class,'bi-trash')]");
By btnDelete=By.xpath("(//button[@type='button'])[11]");
By noCancelBtn = By.xpath("//button[contains(.,'No, Cancel')]");
public CancelDeleteUser(WebDriver driver) {
	this.driver=driver;
}
public void canceldelete() {
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	wait.until(ExpectedConditions.elementToBeClickable(linkAdmin));
	driver.findElement(linkAdmin).click();
	JavascriptExecutor js = (JavascriptExecutor) driver;
	js.executeScript("window.scrollBy(0,500)");
	// username must be a string
	String userName=wait.until(ExpectedConditions.visibilityOfElementLocated(usernameHeader)).getText();
	driver.findElement(usernameHeader);
	if(!userName.equals ("Admin")) {
		wait.until(ExpectedConditions.elementToBeClickable(btnDelete));
		driver.findElement(btnDelete).click();
		wait.until(ExpectedConditions.elementToBeClickable(noCancelBtn));
		driver.findElement(noCancelBtn).click();
		System.out.println("user canceled to be deleted");
	}
}
}
