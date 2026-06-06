package Pages;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
public class EditJob {
	WebDriver driver;
	By linkAdmin=By.xpath("//span[normalize-space()='Admin']");
	By jobMenu = By.xpath("//span[normalize-space()='Job']");
	By linkJobTitle=By.xpath("//a[normalize-space()='Job Titles']");
	By btnEdit=By.xpath("//body[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[3]/div[1]/div[2]/div[1]/div[1]/div[4]/div[1]/button[2]");
	By jobDescription=By.xpath("//textarea[@placeholder='Type description here']");
	By btnSave=By.xpath("//button[normalize-space()='Save']");

	//Edit Job Title
	public EditJob(WebDriver driver) {
		this.driver=driver;
	}
	public void editJob() {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(linkAdmin));
		driver.findElement(linkAdmin).click();
		wait.until(ExpectedConditions.elementToBeClickable(jobMenu));
		driver.findElement(jobMenu).click();
		wait.until(ExpectedConditions.elementToBeClickable(linkJobTitle));
	    driver.findElement(linkJobTitle).click();
		wait.until(ExpectedConditions.elementToBeClickable(btnEdit)).click();
	    wait.until(ExpectedConditions.visibilityOfElementLocated(jobDescription)).sendKeys("testtt job ffff");
	    wait.until(ExpectedConditions.elementToBeClickable(btnSave));
	    driver.findElement(btnSave).click();
	    WebElement successMessage = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                    By.xpath("//div[contains(@class,'oxd-toast-content')]")
	            )
	    );

	    String actualMessage = successMessage.getText();

	    System.out.println(actualMessage);

	    Assert.assertTrue(actualMessage.contains("Successfully Updated"));

	}
}
