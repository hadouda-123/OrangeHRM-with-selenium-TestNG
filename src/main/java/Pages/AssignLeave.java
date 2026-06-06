package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AssignLeave {
	WebDriver driver;
	By linkLeave=By.cssSelector("a[href='/web/index.php/leave/viewLeaveModule']");
	By linkAssign=By.xpath("//a[normalize-space()='Assign Leave']");
	By employeeName=By.xpath("//input[@placeholder='Type for hints...']");
	By leaveType=By.xpath("//div[@class='oxd-select-text oxd-select-text--active']");
	//By dropdownArrow = By.cssSelector("i.oxd-select-text--arrow");
	By selectOption=(By.xpath("//div[@role='option']//span[text()='CAN - Bereavement']"));
	//div[@class='oxd-select-text oxd-select-text--active oxd-select-text--error']
	public AssignLeave(WebDriver driver) {
		this.driver=driver;
	}
	public void assignleave() {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(linkLeave));
		driver.findElement(linkLeave).click();
		wait.until(ExpectedConditions.elementToBeClickable(linkAssign)).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(employeeName));
		driver.findElement(employeeName).sendKeys("LeaveTest");
		// Wait for autocomplete option and click full name
		WebElement fullName = wait.until(ExpectedConditions.elementToBeClickable(
		 By.xpath("//div[@role='option']//span[contains(text(),'LeaveTest AdminUser')]")));
		fullName.click();
		wait.until(ExpectedConditions.elementToBeClickable(leaveType)).click();
		//
		// Open dropdown
		WebElement leaveTypeDropdown = wait.until(
			    ExpectedConditions.elementToBeClickable(
			        By.xpath("//label[text()='Leave Type']/ancestor::div[contains(@class,'oxd-input-group')]//div[contains(@class,'oxd-select-text')]")
			    )
			);

			leaveTypeDropdown.click();

			wait.until(ExpectedConditions.elementToBeClickable(
			        By.xpath("//div[@role='option']//span[normalize-space()='CAN - FMLA']")))
			    .click();
	}
}
