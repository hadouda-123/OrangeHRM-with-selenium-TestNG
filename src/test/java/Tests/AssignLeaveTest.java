package Tests;

import org.testng.annotations.Test;

import Pages.AssignLeave;

public class AssignLeaveTest extends BaseTest{
@Test(priority=2)
public void assignLeave() {
	AssignLeave assignL=new AssignLeave(driver);
	assignL.assignleave();
}
}
