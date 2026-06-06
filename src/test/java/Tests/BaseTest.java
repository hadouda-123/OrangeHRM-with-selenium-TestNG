package Tests;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
public class BaseTest {
	//déclaration variable webdriver
	protected static WebDriver driver;
	//procédure setup 
	//beforeTest or BeforeMethod
	@Parameters("url")
	@BeforeTest
	public void setup(String url) {
//		WebDriverManager.chromedriver().setup();
	driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(url);
	}
	@AfterTest
	public void closetest() {
		//driver.quit();
	}
}
