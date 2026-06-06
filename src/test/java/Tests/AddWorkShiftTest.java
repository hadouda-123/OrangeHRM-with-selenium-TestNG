package Tests;

import org.testng.annotations.Test;

import Pages.AddWorkShift;

public class AddWorkShiftTest extends BaseTest{
@Test(priority=2)
public void addWork() {
	AddWorkShift addW=new AddWorkShift(driver);
	addW.addWork();
}
}
