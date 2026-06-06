package Tests;

import org.testng.annotations.Test;

import Pages.SearchLeaveList;

public class SearchLeaveListTest extends BaseTest{
@Test(priority=2)
public void searchlist() {
	SearchLeaveList searchL=new SearchLeaveList(driver);
	searchL.searchList();
}
}
