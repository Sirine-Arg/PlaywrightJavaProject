package tests;

import org.testng.SkipException;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.LoginPage;

public class LoginTestOrange2 extends BaseTest {

	@Test
	public void loginTest1() {
		LoginPage loginpage = new LoginPage(page);
		HomePage homepage = new HomePage(page);

		test.info("Navigating to login page");
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		test.info("Adding username");
		loginpage.addUsername("Admin");
		
		test.info("Adding password");
		loginpage.addPassword("admin123");
		
		test.info("Clicking login button");
		loginpage.clickLoginbutton();
		
		test.info("Checking home page");
		homepage.clickTimeink();
		
		test.info("All steps are completed");

	}
	
	@Test
	public void loginTest2() {
		
		test.skip("Skipping this test");
		throw new SkipException("Skipping this test");
		
	}
	
	@Test
	public void loginTest3() {
		LoginPage loginpage = new LoginPage(page);
		HomePage homepage = new HomePage(page);

		test.info("Navigating to login page");
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		test.info("Adding username");
		loginpage.addUsername("Admin");
		
		test.info("Adding password");
		loginpage.addPassword("admin123");
		
		test.info("Clicking login button");
		loginpage.clickLoginbutton();
		
		test.info("Checking home page");
		homepage.clickVerificationLink();
		
		test.info("All steps are completed");

	}
	
	
}
