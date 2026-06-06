package Tests;

import org.testng.annotations.Test;

import Pages.EditUser;

public class EditUserTest extends BaseTest{
@Test(priority=4)
public void editU() {
EditUser edit=new EditUser(driver); 
	edit.edituser();
	edit.verifyEdit();
}
}
