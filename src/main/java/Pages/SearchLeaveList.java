package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchLeaveList {
WebDriver driver;
By linkLeave=By.cssSelector("a[href='/web/index.php/leave/viewLeaveModule']");
By inputDate1=By.xpath("//div[@class='oxd-table-filter']//div[1]//div[1]//div[1]//div[1]//div[2]//div[1]//div[1]//input[1]");
By inputDate2=By.xpath("//div[@class='oxd-form-row']//div[2]//div[1]//div[2]//div[1]//div[1]//input[1]");
By status=By.xpath("//div[@class='oxd-multiselect-wrapper']//div[@class='oxd-select-text oxd-select-text--active']");
By sheduled=By.xpath("//span[normalize-space()='Cancelled']");
//By leaveType=By.xpath("//body[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[2]/form[1]/div[1]/div[1]/div[4]/div[1]/div[2]/div[1]/div[1]");
By CAN = By.xpath("//div[text()='CAN - Bereavement']");
By employeeName=By.xpath("//input[@placeholder='Type for hints...']");
By btnSearch=By.xpath("//button[normalize-space()='Search']");
public SearchLeaveList(WebDriver driver) {
	this.driver=driver;
}
public void searchList() {
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	wait.until(ExpectedConditions.elementToBeClickable(linkLeave)).click();
	wait.until(ExpectedConditions.presenceOfElementLocated(inputDate1));
	WebElement input1=driver.findElement(inputDate1);
	input1.clear();
	input1.sendKeys("2026-1-05");
	wait.until(ExpectedConditions.presenceOfElementLocated(inputDate2));
	WebElement input2=driver.findElement(inputDate2);
	input2.clear();
	input2.sendKeys("2026-8-19");
	wait.until(ExpectedConditions.elementToBeClickable(status)).click();
	driver.findElement(sheduled).click();
	//driver.findElement(leaveType).click();

	// Click the dropdown container
	WebElement dropdown = wait.until(
	    ExpectedConditions.elementToBeClickable(
	        By.xpath("//label[text()='Leave Type']/ancestor::div[contains(@class,'oxd-input-group')]//div[contains(@class,'oxd-select-text')]")
	    )
	);

	dropdown.click();

	// Wait a little for animation
	//Thread.sleep(2000);

	// Click option
	WebElement option = wait.until(
	    ExpectedConditions.elementToBeClickable(
	        By.xpath("//div[contains(@class,'oxd-select-option')]//*[contains(text(),'CAN - FMLA')]")
	    )
	);

	option.click();
	driver.findElement(employeeName).sendKeys("Vijaysin ad");
	// Wait for autocomplete option and click full name
	WebElement fullName = wait.until(
	        ExpectedConditions.elementToBeClickable(
	                By.xpath("//div[@role='option']//span[contains(text(),'Vijaysin ad Jadha')]")
	        )
	);

	fullName.click();
	// select Sub Unit
	// Click Sub Unit dropdown
	WebElement dropdown2 = wait.until(
	    ExpectedConditions.elementToBeClickable(
	        By.xpath("//label[text()='Sub Unit']/ancestor::div[contains(@class,'oxd-input-group')]//div[contains(@class,'oxd-select-text')]")
	    )
	);

	dropdown2.click();
	// Wait until options appear
	WebElement option2 = wait.until(
	    ExpectedConditions.visibilityOfElementLocated(
	        By.xpath("//div[@role='listbox']//span[contains(text(),'Administration')]")
	    )
	);

	// Click option using JavaScript
	JavascriptExecutor js = (JavascriptExecutor) driver;
	option2.click();
	//click btn search
	driver.findElement(btnSearch).click();
}
}
