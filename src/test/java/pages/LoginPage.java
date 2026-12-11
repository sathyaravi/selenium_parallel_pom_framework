package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private WebDriver driver;

    private WebDriverWait wait;



    public LoginPage(WebDriver driver){

        this.driver=driver;

        this.wait=new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void enterEmail(String email){

        WebElement element1=wait.until(ExpectedConditions.visibilityOfElementLocated((By.xpath("//input[@data-qa='login-email']"))));
        element1.sendKeys(email);

    }

    public void enterPassword(String password){
        WebElement element2=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@data-qa='login-password']")));
        element2.sendKeys(password);

    }

    public void clickLogin(){
        WebElement element3 = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@data-qa='login-button']")));
        element3.click();

    }

    public String getErrorMsg(){

        return  wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("div.login-form p")
                )
        ).getText().trim();

    }

    public String loggedInMsg(){

        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[contains(., 'Logged in as')]"))).getText();
    }

}
