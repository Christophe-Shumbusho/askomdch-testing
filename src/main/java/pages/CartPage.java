package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartPage {
    WebDriver driver;
    ProductDetailPage productDetailPage;
    WebDriverWait wait;
    private By unitPrice = By.cssSelector("td.product-price bdi");
    private By totalPrice = By.cssSelector("td.product-subtotal bdi");
    private By updateButton = By.name("update_cart");
    private By qtyInput = By.cssSelector("input.qty");

    private By checkoutButton = By.cssSelector("a.checkout-button.button.alt.wc-forward");

    public CartPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public double updateProductQuantity(String num) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        String unitPriceText = wait
                .until(ExpectedConditions.presenceOfElementLocated(unitPrice))
                .getText()
                .replace("$", "");

        double unit = Double.parseDouble(unitPriceText);

        WebElement qty = driver.findElement(qtyInput);
        qty.clear();
        qty.sendKeys(num);

        double expectedSum = unit * Double.parseDouble(num);
        System.out.println("Expected sum: " + expectedSum);

        String oldTotal = driver.findElement(totalPrice).getText();

        wait.until(ExpectedConditions.elementToBeClickable(updateButton)).click();

        wait.until(driver ->
                (Boolean) ((JavascriptExecutor) driver)
                        .executeScript("return jQuery.active === 0")
        );

        wait.until(ExpectedConditions.not(
                ExpectedConditions.textToBe(totalPrice, oldTotal)
        ));

        String newTotalText = driver.findElement(totalPrice)
                .getText()
                .replace("$", "");

        double actualSum = Double.parseDouble(newTotalText);

        System.out.println("Actual sum: " + actualSum);
        return actualSum;
    }

    public CheckoutPage proceedToCheckout() {
        wait.until(ExpectedConditions.elementToBeClickable(checkoutButton)).click();
        return new CheckoutPage(driver);
    }

    public CartPage viewCartPage(){
        WebElement viewCart = driver.findElement(By.cssSelector("a[href='https://askomdch.com/cart/']"));
        wait.until(ExpectedConditions.elementToBeClickable(viewCart)).click();
        return new CartPage(driver);
    }




}
