package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{
    public LoginPage(WebDriver driver){
        super(driver);
    }
    @FindBy(xpath="//input[@id='input-email']")
    WebElement putEmail;

    @FindBy(xpath = "//input[@id='input-password']")
    WebElement putPassword;

    @FindBy(xpath = "//input[@class='btn btn-primary']")
    WebElement btnLogin;

    public void setPutEmail(String email){
        putEmail.sendKeys(email);
    }

    public void setPutPassword(String pwd){
        putPassword.sendKeys(pwd);
    }

    public void clickBtnLogin() {
        btnLogin.click();
    }

}
