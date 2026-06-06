package Tests;

import org.testng.annotations.Test;

import Pages.AddJobTitle;

public class AddJobTest extends BaseTest {
@Test(priority=2)
public void addjob() {
	AddJobTitle addJ=new AddJobTitle(driver);
	addJ.addJob();

}
}
