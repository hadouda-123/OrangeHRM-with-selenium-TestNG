package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class EditUser {
WebDriver driver;

By linkAdmin=By.xpath("//span[normalize-space()='Admin']");
By btnEdit=By.xpath("//body[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[2]/div[3]/div[1]/div[2]/div[1]/div[1]/div[6]/div[1]/button[2]");
By employeeName=By.xpath("//input[@placeholder='Type for hints...']");
By saveButton = By.cssSelector("button[type='submit']");
By successMessage = By.xpath("//p[contains(text(),'Successfully Updated')]");
public EditUser(WebDriver driver) {
	this.driver=driver;
}
public void edituser() {
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	wait.until(ExpectedConditions.elementToBeClickable(linkAdmin));
	driver.findElement(linkAdmin).click();
	JavascriptExecutor js = (JavascriptExecutor) driver;
	js.executeScript("window.scrollBy(0,500)");
	wait.until(ExpectedConditions.elementToBeClickable(btnEdit));
	driver.findElement(btnEdit).click();
	wait.until(ExpectedConditions.visibilityOfElementLocated(employeeName));
	WebElement employee=driver.findElement(employeeName);
	employee.clear();
	employee.sendKeys("Chris Smith");
	// Wait for autocomplete dropdown
	WebElement fullName = wait.until(
	    ExpectedConditions.elementToBeClickable(
	        By.xpath("//div[@role='listbox']//span[text()='Chris B Smith']")
	    )
	);
	// Click complete name
	fullName.click();
	wait.until(ExpectedConditions.elementToBeClickable(saveButton));
	driver.findElement(saveButton).click();
}
public void verifyEdit() {
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	WebElement toast = wait.until(
	    ExpectedConditions.visibilityOfElementLocated(
	        By.xpath("//div[contains(@class,'oxd-toast-content')]")
	    )
	);

	System.out.println(toast.getText());
}

}


