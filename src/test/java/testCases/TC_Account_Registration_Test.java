package testCases;

import org.apache.commons.lang3.RandomStringUtils;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC_Account_Registration_Test extends BaseClass {

    @Test
    public void verify_account_registration() {

        logger.info("*****Started Tc Account Registration Test******");
        try {
            HomePage hp = new HomePage(driver);
            hp.clickMyAccount();
            logger.info("Clicked on my account link.");
            hp.clickRegister();

            logger.info("Clicked on register Link");

            AccountRegistrationPage regPage = new AccountRegistrationPage(driver);

            logger.info("Providing customer details");

            regPage.setFirstName(randomString().toUpperCase());
            regPage.setLastName(randomString().toUpperCase());
            regPage.setEmail(randomString() + "@gmail.com");
            regPage.setTelephone(randomNumber());

//        String password = randomAlphaNumeric();
            regPage.setPassword("Admin@1234");
            regPage.setConfirmPassword("Admin@1234");
            regPage.clickCheckPolicy();
            regPage.ClickBtnContinue();

            logger.info("Validating expected message");

            String confmsg = regPage.getConfirmationMsg();
            Assert.assertEquals(confmsg, "Your Account Has Been Created!");
        }
        catch (Exception e)
        {
            logger.error("Test failed...");
            logger.debug("Debug logs....");
            Assert.fail();
        }
    }
}
