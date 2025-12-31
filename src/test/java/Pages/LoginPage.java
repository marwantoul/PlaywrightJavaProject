package Pages;

import com.microsoft.playwright.Page;

public class LoginPage {

    private final String Username = "input[name='username']";
    private final String Password = "input[name='password']";
    private final String LoginButton = "button[type='submit']";
    private Page page;

    public LoginPage(Page page) {

        this.page = page;

    }

    public void login(String username, String password) {
        page.fill(Username, username);
        page.fill(Password, password);
        page.click(LoginButton);


    }
}
