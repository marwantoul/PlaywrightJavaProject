package Tests;

import Base.BaseTest;
import Pages.HomePage;
import Pages.LoginPage;
import com.microsoft.playwright.Page;
import org.testng.annotations.Test;




public class LoginTest extends BaseTest {

    @Test
    public void LoginTest(){
        LoginPage loginpage = new LoginPage(page);
        HomePage homepage = new HomePage(page);
        test.info("Navigation to login page");
        page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        test.info("Adding UserName");
        test.info("Adding Password");
        loginpage.login("Admin","admin123");
        test.info("Clicking login button");
        test.info("Cheking homepage");
        homepage.clickTimeLink();
        test.info("Test PAssed");

    }


    }



