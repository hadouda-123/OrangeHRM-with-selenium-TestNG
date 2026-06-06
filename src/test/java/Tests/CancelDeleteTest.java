package Tests;

import org.testng.annotations.Test;

import Pages.CancelDeleteUser;

public class CancelDeleteTest extends BaseTest {
@Test(priority=2)
public void cancelUser() {
	CancelDeleteUser cancel=new CancelDeleteUser(driver);
	cancel.canceldelete();
}
}
