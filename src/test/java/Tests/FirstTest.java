package Tests;

import org.testng.annotations.Test;

import Base.BaseTest;

public class FirstTest extends BaseTest {

    @Test
    public void verifyTitle() {
        page.navigate("https://google.com/ncr");
        // Optional: Handle cookie popup
        if (page.isVisible("button:has-text('Accept all')")) {
            page.click("button:has-text('Accept all')");
        }
        System.out.println("The Page Title is : " + page.title());

    }

}
