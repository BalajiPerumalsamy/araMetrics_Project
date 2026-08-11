package com.positiveTests;

import com.araMetricsPage.LoginWithGooglePage;
import com.basePage.BaseClass;
import com.listeners.MyListener;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(MyListener.class)
public class LoginWithGooglePageTest
{
    BaseClass baseClass;
    LoginWithGooglePage googleLogin;

    @BeforeMethod
    public void setup()
    {
        baseClass=new BaseClass();
        baseClass.navigateToApplication();
    }

    @Test
    public void verifyGoogleLogin()
    {
        googleLogin=new LoginWithGooglePage();
        googleLogin.loginWithGoogle(baseClass.properties.getProperty("googleAccount"),
                baseClass.properties.getProperty("googlePassword"));
        Assert.assertTrue(googleLogin.verifyGoogleLoginFunction.isDisplayed(),
                "couldn't navigate to Dashboard page");
        Assert.assertTrue(googleLogin.toastMessage.isDisplayed(),
                "couldn't navigate to Dashboard page");
    }

    @AfterMethod
    public void tearDown()
    {
        baseClass.quitApplication();
    }
}
