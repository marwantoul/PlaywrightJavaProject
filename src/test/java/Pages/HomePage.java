package Pages;

import com.microsoft.playwright.Page;

public class HomePage {

    private final Page page;
    private final String timeLink = ".orangehrm-attendance-card-action";

    public HomePage(Page page) {
        this.page = page;
    }

    public void clickTimeLink() {
        page.locator(timeLink).click();
    }
}
