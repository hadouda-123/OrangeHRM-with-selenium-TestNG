package Tests;

import org.testng.annotations.Test;

import Pages.AddUser;

public class AddUserTest extends BaseTest {
@Test(priority=3)
public void addusertest() {
	AddUser add=new AddUser(driver);
	add.adduser();
}
}
