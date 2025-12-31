package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegisterPage {
    WebDriver driver;
    WebDriverWait wait;
    private By userNameField = By.id("reg_username");
    private By EmailAddress = By.id("reg_email");
    private By passwordField = By.id("reg_password");
    private By registerButton = By.cssSelector("button[name='register']");


    public RegisterPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void setUserName(String userName){

        driver.findElement(userNameField).sendKeys(userName);
    }

    public void setEmailAddress(String Email){
        driver.findElement(EmailAddress).sendKeys(Email);

    }
    public void setPassword(String password){
        driver.findElement(passwordField).sendKeys(password);
    }
    public void clickRegisterButton(){

        driver.findElement(registerButton).click();
    }

}
