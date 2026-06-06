package Tests;

import org.testng.annotations.Test;

import Pages.SearchUser;

public class SearchUserTest extends BaseTest{
@Test(priority=2)
public void search() {
	SearchUser searchu=new SearchUser(driver);
	searchu.searchuser("axelsoto18");
}
}
