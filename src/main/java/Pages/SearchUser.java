package Pages;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchUser {
WebDriver driver;
WebDriverWait wait;
By linkAdmin=By.xpath("//span[normalize-space()='Admin']");
By username=By.xpath("//div[@class='oxd-input-group oxd-input-field-bottom-space']//div//input[@class='oxd-input oxd-input--active']");
By selectDropdown=By.xpath("//div[contains(@class,'oxd-select-text-input')]");
By essMenu = By.xpath("//div[contains(@class,'oxd-select-option')]//*[text()='ESS']");
By employeeName=By.xpath("//input[@placeholder='Type for hints...']");
By dropdownStatus=By.xpath("//body[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[2]/form[1]/div[1]/div[1]/div[4]/div[1]/div[2]/div[1]/div[1]");
By Enabled=By.xpath("//div[contains(@class,'oxd-select-option')]//*[text()='Enabled']");
By btnSearch=By.xpath("//button[normalize-space()='Search']");
public SearchUser(WebDriver driver) {
	this.driver=driver;
}
public void searchuser(String user) {
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	WebElement element = wait.until(ExpectedConditions.elementToBeClickable(linkAdmin));
	driver.findElement(linkAdmin).click();
	wait.until(ExpectedConditions.presenceOfElementLocated(username));
	driver.findElement(username).sendKeys(user);
	wait.until(ExpectedConditions.elementToBeClickable(selectDropdown));
	driver.findElement(selectDropdown).click();
wait.until(ExpectedConditions.elementToBeClickable(essMenu));
driver.findElement(essMenu).click();
	//
wait.until(ExpectedConditions.presenceOfElementLocated(employeeName));
WebElement employee=driver.findElement(employeeName);
	employee.clear();
employee.sendKeys("Axel Axel");
WebElement suggestion = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='listbox']//span[contains(text(),'Axel Axel Axel')]")));
suggestion.click();
wait.until(ExpectedConditions.elementToBeClickable(dropdownStatus)).click();
wait.until(ExpectedConditions.elementToBeClickable(Enabled)).click();
driver.findElement(btnSearch).click();
}

}
