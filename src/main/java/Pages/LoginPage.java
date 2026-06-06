package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
	WebDriver driver;
	WebDriverWait wait;
//Locators
	By User = By.xpath("//input[@name='username']");
	By Password=By.name("password");
	By btnLogin=By.xpath("//button[normalize-space()='Login']");
	//constructor
	public LoginPage(WebDriver driver) {
		this.driver=driver;
	}
	public void login(String username,String pwd) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(User));
		driver.findElement(User).sendKeys(username);
		wait.until(ExpectedConditions.visibilityOfElementLocated(Password));
		driver.findElement(Password).sendKeys(pwd);
		driver.findElement(btnLogin).click();
	}
}
