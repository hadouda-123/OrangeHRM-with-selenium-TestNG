package Tests;

import org.testng.annotations.Test;

import Pages.EditJob;

public class EditJobTest extends BaseTest {
@Test(priority=2)
public void editJob() {
	EditJob edit=new EditJob(driver);
	edit.editJob();
}
}
