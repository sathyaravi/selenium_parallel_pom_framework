package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.ConfigReader;

public class BaseTest {

    private static final ThreadLocal<WebDriver> driver=new ThreadLocal<>();

    public WebDriver getDriver(){
        return driver.get();
    }


    @BeforeMethod
    public void setUp(){

        driver.set(new ChromeDriver());

        getDriver().get(ConfigReader.get("base.url"));

    }


    @AfterMethod(alwaysRun = true)

    public void tearDown(){
        try {
            if (getDriver() != null) {

                getDriver().quit();
            }
        }finally {
            driver.remove();
        }

    }

}
