package Pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
public class AddUser {
WebDriver driver;
By linkAdmin=By.xpath("//span[normalize-space()='Admin']");
By btnAdd=By.xpath("//button[normalize-space()='Add']");
By dropdown = By.cssSelector("div[class='oxd-grid-2 orangehrm-full-width-grid'] div:nth-child(1) div:nth-child(1) div:nth-child(2) div:nth-child(1) div:nth-child(1) div:nth-child(2)");
By essMenu = By.xpath("//div[contains(@class,'oxd-select-option')]//*[text()='ESS']");
By employeName=By.cssSelector("input[placeholder='Type for hints...']");
By status=By.xpath("(//div[@class='oxd-select-text oxd-select-text--active'])[2]");
By Disabled=By.xpath("//div[contains(@class,'oxd-select-option')]//*[text()='Enabled']");
By username=By.xpath("//input[@autocomplete='off']");
By pwd=By.xpath("(//input[@type='password'])[1]");
By confrimPWD=By.xpath("(//input[@type='password'])[2]");
By btnSave=By.xpath("//button[normalize-space()='Save']");
public AddUser(WebDriver driver) {
	this.driver=driver;
}
public void adduser() {
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	WebElement element = wait.until(ExpectedConditions.elementToBeClickable(linkAdmin));
	driver.findElement(linkAdmin).click();
	wait.until(ExpectedConditions.elementToBeClickable(btnAdd)).click();
	wait.until(ExpectedConditions.elementToBeClickable(dropdown));
	driver.findElement(dropdown).click();
wait.until(ExpectedConditions.elementToBeClickable(essMenu));
driver.findElement(essMenu).click();
wait.until(ExpectedConditions.visibilityOfElementLocated(employeName));
driver.findElement(employeName).sendKeys("Ranga Akunuri");
wait.until(ExpectedConditions.elementToBeClickable(status));
driver.findElement(status).click();
wait.until(ExpectedConditions.elementToBeClickable(Disabled));
driver.findElement(Disabled).click();
wait.until(ExpectedConditions.visibilityOfElementLocated(username));
driver.findElement(username).sendKeys("Admin1224");

wait.until(ExpectedConditions.visibilityOfElementLocated(pwd));
driver.findElement(pwd).sendKeys("hajji1234");
wait.until(ExpectedConditions.visibilityOfElementLocated(confrimPWD));
driver.findElement(confrimPWD).sendKeys("hajji1234");
driver.findElement(btnSave).click();
	}
}

//


