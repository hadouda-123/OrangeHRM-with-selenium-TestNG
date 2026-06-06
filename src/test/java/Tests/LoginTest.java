package Tests;

import org.testng.annotations.Test;

import Pages.LoginPage;

public class LoginTest extends BaseTest {
@Test(priority=1)
public void logintest() {
	LoginPage loginpage=new LoginPage(driver) ;
	loginpage.login("Admin", "admin123");

	
}
}
