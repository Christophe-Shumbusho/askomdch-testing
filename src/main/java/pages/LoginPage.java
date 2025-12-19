package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    WebDriver driver;
    WebDriverWait wait;
    private By emailOrPasswordField = By.id("username");
    private By passwordField = By.id("password");
    private By loginButton = By.cssSelector("button[name='login']");
    private By accountMessage = By.cssSelector("div.woocommerce-MyAccount-content p");
    public LoginPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void setEmailOrUserName(String userNameOrEmail){
        driver.findElement(emailOrPasswordField).sendKeys(userNameOrEmail);
    }

    public void setPasswordField(String password){
        driver.findElement(passwordField).sendKeys(password);
    }
    public String clickLoginButton(){
        driver.findElement(loginButton).click();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(accountMessage)).getText();

    }

    public String getSuccessfullMessage(){
        return driver.findElement(accountMessage).getText();

    }
}
