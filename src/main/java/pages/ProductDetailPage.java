package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;


public class ProductDetailPage {
    WebDriver driver;
    private final WebDriverWait wait;
    private final By addToCart = By.name("add-to-cart");
    private final By viewCart = By.cssSelector("a[class='button wc-forward']");
    private final By productTitle = By.cssSelector("h1[class ='product_title entry-title']");
    private final By addSuccessfulMessage = By.cssSelector("div.woocommerce-message");
    private final By cartTitle = By.cssSelector("h1[class='has-text-align-center']");

    public ProductDetailPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isProductTitleDisplayed(){
        System.out.println(wait.until(ExpectedConditions.visibilityOfElementLocated(productTitle))
                .getText());
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productTitle))
                .isDisplayed();
    }
    public void clickAddToCart(){
        wait.until(ExpectedConditions.elementToBeClickable(addToCart)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(addSuccessfulMessage)).getText();

    }

    public String getSuccessfulMessage(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(addSuccessfulMessage)).getText();
    }

    public String getPageTitle(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartTitle)).getText();
    }

    public CartPage ViewCart(){
        driver.findElement(viewCart).click();
        return new CartPage(driver);
    }

}
