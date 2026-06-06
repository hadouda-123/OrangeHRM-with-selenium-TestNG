package Tests;

import org.testng.annotations.Test;

import Pages.DeleteUser;

public class DeleteUserTest extends BaseTest {
@Test(priority=2)
public void deleteU() {
	DeleteUser delete=new DeleteUser(driver);
	delete.deleteUser();
	delete.assertMsg();
}
}
