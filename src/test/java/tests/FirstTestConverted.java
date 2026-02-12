package tests;

import org.testng.annotations.Test;

import base.BaseTest;

public class FirstTestConverted extends BaseTest {

	@Test
	public void verifyTitle() {
		page.navigate("https://google.com/ncr");
		// Optional: Handle cookie popup
		if (page.isVisible("button:has-text('Accept all')")) {
			page.click("Button:has-text('Accept all')");
		}

		System.out.println("Google NCR opened successfully...!");
		System.out.println("The page title is : " + page.title());
		
	}



}
