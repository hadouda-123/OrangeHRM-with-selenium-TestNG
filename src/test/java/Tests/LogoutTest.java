package Tests;

import org.testng.annotations.Test;

import Pages.LogoutPage;

public class LogoutTest extends BaseTest{
@Test(priority=2)
public void logout() {
	LogoutPage log=new LogoutPage(driver);
	log.logout();
	log.assertLogout();
}
}
