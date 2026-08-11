package com.araMetricsPage;

import com.basePage.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginWithGooglePage extends BaseClass
{
    public LoginWithGooglePage()
    {
        super();
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath="//button[text()='Login']")
    WebElement clickLoginButton;

    @FindBy(xpath="//button[text()='Continue with Google']")
    WebElement google;

    @FindBy(xpath="//input[@type='text']")
    WebElement userName;

    @FindBy(xpath="//span[text()='Next']")
    WebElement clickNextButton;

    @FindBy(xpath="//input[@type='password']")
    WebElement password;

    @FindBy(xpath="//button[@type='submit']")
    WebElement loginButton;

    @FindBy(xpath="//div[@data-item-index='0']")
    WebElement selectGoogleAccount;

    public @FindBy(xpath="//div[text()='Home']")
    WebElement verifyGoogleLoginFunction;

    public @FindBy(xpath="//div[text()='Logged in successfully!']")
    WebElement toastMessage;

    public void loginWithGoogle(String email, String pass)
    {
        clickButton(clickLoginButton);
        clickButton(google);
        writeText(email,userName);
        clickButton(clickNextButton);
        writeText(pass,password);
        clickButton(loginButton);
    }
}
