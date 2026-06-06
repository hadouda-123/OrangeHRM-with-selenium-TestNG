package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class AddWorkShift {
WebDriver driver;
By linkAdmin=By.xpath("//span[normalize-space()='Admin']");
By jobMenu = By.xpath("//span[normalize-space()='Job']");
By linkworkShift=By.xpath("//a[normalize-space()='Work Shifts']");
By addButton = By.xpath("//button[normalize-space()='Add']");
By shiftName=By.xpath("//div[@class='oxd-grid-2 orangehrm-full-width-grid']//div[@class='oxd-grid-item oxd-grid-item--gutters']//div[@class='oxd-input-group oxd-input-field-bottom-space']//div//input[@class='oxd-input oxd-input--active']");
By hourStart=By.xpath("//body/div[@id='app']/div[@class='oxd-layout orangehrm-upgrade-layout']/div[@class='oxd-layout-container']/div[@class='oxd-layout-context']/div[@class='orangehrm-background-container']/div[@class='orangehrm-card-container']/form[@class='oxd-form']/div[@class='oxd-form-row']/div[@class='oxd-grid-4 orangehrm-full-width-grid']/div[1]/div[1]/div[2]/div[1]/div[1]/input[1]");
By hourEnd=By.xpath("//div[@class='oxd-form-row']//div[2]//div[1]//div[2]//div[1]//div[1]//input[1]");
By employeeInput = By.cssSelector("input[placeholder='Type for hints...']");By btnSave=By.xpath("//button[normalize-space()='Save']");
public AddWorkShift(WebDriver driver) {
	this.driver=driver;
}
public void addWork() {
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	wait.until(ExpectedConditions.elementToBeClickable(linkAdmin));
	driver.findElement(linkAdmin).click();
	wait.until(ExpectedConditions.elementToBeClickable(jobMenu));
	driver.findElement(jobMenu).click();
	wait.until(ExpectedConditions.elementToBeClickable(linkworkShift)).click();
	wait.until(ExpectedConditions.elementToBeClickable(addButton));
	driver.findElement(addButton).click();
	wait.until(ExpectedConditions.visibilityOfElementLocated(shiftName)).sendKeys("KightenTT");
    wait.until(ExpectedConditions.visibilityOfElementLocated(hourStart));
    WebElement hourS=driver.findElement(hourStart);
    hourS.clear();
    hourS.sendKeys("09:00 AM");
    wait.until(ExpectedConditions.visibilityOfElementLocated(hourEnd));
    WebElement hourE=driver.findElement(hourEnd);
    hourE.clear();
    hourE.sendKeys("06:00 PM");
    wait.until(ExpectedConditions.visibilityOfElementLocated(employeeInput)).sendKeys("testt");
    wait.until(ExpectedConditions.elementToBeClickable(btnSave)).click();
    //assert message success
 // Click Save
    driver.findElement(By.xpath("//button[@type='submit']")).click();

    // Wait for success message

    WebElement successMsg = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//div[contains(@class,'oxd-toast-content')]")
            )
    );

    String actual = successMsg.getText();

    System.out.println(actual);

    Assert.assertTrue(actual.contains("Successfully Saved"));
}
}
