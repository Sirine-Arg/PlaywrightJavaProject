package pages;

import com.microsoft.playwright.Page;

public class HomePage {

	private final Page page;
	private final String verificationLink = "getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(\"Time\"))";
    private final String timeLink = "//*[@id=\"app\"]/div[1]/div[1]/header/div[1]/div[1]/span/h6";
	public HomePage(Page page) {
		this.page = page;
	}

	public void clickTimeink() {
		
		page.locator(timeLink).click();
	}

	public void clickVerificationLink() {
		page.locator(verificationLink).click();
	}
}
