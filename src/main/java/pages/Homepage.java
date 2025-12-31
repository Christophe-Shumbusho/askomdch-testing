package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Homepage {
    WebDriver driver;
    private WebDriverWait wait;
    private By storeMenu = By.linkText("Store");
    private By homePageBanner = By.className("wp-block-cover__inner-container");


    public Homepage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }

    public boolean isHomePageLoaded(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(homePageBanner))
                .isDisplayed();

    }

    public StorePage clickStoreMenu(){
        wait.until(ExpectedConditions.elementToBeClickable(storeMenu)).click();
        return new StorePage(driver);
    }

    public RegisterPage accessRegisterForm(){
        driver.findElement(By.linkText("Account")).click();
        return new RegisterPage(driver);
    }

    public LoginPage accessLoginForm(){
        driver.findElement(By.linkText("Account")).click();
        return new LoginPage(driver);

    }

    public StorePage clickToMenPage(){
        driver.findElement(By.linkText("Store")).click();
        return new StorePage(driver);
    }

}
