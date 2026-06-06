package Pages;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddJobTitle {
WebDriver driver;
By linkAdmin=By.xpath("//span[normalize-space()='Admin']");
By jobMenu = By.xpath("//span[normalize-space()='Job']");
By linkJobTitle=By.xpath("//a[normalize-space()='Job Titles']");
By addBtn = By.xpath("//button[normalize-space()='Add']");
By jobTitle=By.xpath("//div[@class='oxd-input-group oxd-input-field-bottom-space']//div//input[@class='oxd-input oxd-input--active']");
By jobDescription=By.xpath("//textarea[@placeholder='Type description here']");
By btnBrowser=By.xpath("//div[@class='oxd-file-button']");
By btnUpload=By.xpath("//input[@type='file']");
By btnSave=By.xpath("//button[normalize-space()='Save']");
public AddJobTitle(WebDriver driver) {
	this.driver=driver;
}
public void addJob() {
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	wait.until(ExpectedConditions.elementToBeClickable(linkAdmin));
	driver.findElement(linkAdmin).click();
	wait.until(ExpectedConditions.elementToBeClickable(jobMenu));
	driver.findElement(jobMenu).click();
	wait.until(ExpectedConditions.elementToBeClickable(linkJobTitle));
    driver.findElement(linkJobTitle).click();
	wait.until(ExpectedConditions.elementToBeClickable(addBtn));
	driver.findElement(addBtn).click();
	wait.until(ExpectedConditions.visibilityOfElementLocated(jobTitle)).sendKeys("QA Analyst");
    wait.until(ExpectedConditions.visibilityOfElementLocated(jobDescription)).sendKeys("testtt job");
    wait.until(ExpectedConditions.elementToBeClickable(btnBrowser)).click();
    WebElement upload = driver.findElement(By.xpath("//input[@type='file']"));
    upload.sendKeys("C:\\Users\\hajji\\Cahier-de-recette.docx");
    wait.until(ExpectedConditions.elementToBeClickable(btnSave));
    driver.findElement(btnSave).click();
    System.out.println("Job added successfully");
}


}
