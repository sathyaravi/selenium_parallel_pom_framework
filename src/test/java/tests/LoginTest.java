package tests;

import base.BaseTest;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.ConfigReader;


public class LoginTest extends BaseTest {


    @Test
    public void validLogin(){

        LoginPage loginPage=new LoginPage(getDriver());

        loginPage.enterEmail(ConfigReader.get("login.email"));

        loginPage.enterPassword(ConfigReader.get("login.password"));

        loginPage.clickLogin();

        System.out.println(loginPage.loggedInMsg());

        Assert.assertTrue(loginPage.loggedInMsg().contains("Jane"),"User should be logged in !!!");

        System.out.println(
                "Thread ID: " + Thread.currentThread().getId()
        );

    }

    @Test
    public void invalidLogin(){
        LoginPage loginPage=new LoginPage(getDriver());

        loginPage.enterEmail("TestJane@mail.com");

        loginPage.enterPassword("Test@12345");

        loginPage.clickLogin();

        Assert.assertEquals(loginPage.getErrorMsg(), "Your email or password is incorrect!");

        System.out.println(
                "Thread ID: " + Thread.currentThread().getId()
        );

    }

}
