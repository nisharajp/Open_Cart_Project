package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC_Login_Test extends BaseClass {

    @Test
    public void verify_login(){

//HomePage
        HomePage hp = new HomePage(driver);
        hp.clickMyAccount();
        hp.clickLogin();

        //LoginPage
        LoginPage lp = new LoginPage(driver);
        lp.setPutEmail(p.getProperty("email"));
        lp.setPutPassword(p.getProperty("password"));
        lp.clickBtnLogin();

        //MyAccountPage
        MyAccountPage myp = new MyAccountPage(driver);
        boolean targetPage = myp.isMyAccountPageExists();
//       Assert.assertEquals(targetPage, true, "Login failed");
        Assert.assertTrue(targetPage);
    }
}
