package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class MenPage {

     WebDriver driver;
     WebDriverWait wait;



    private By productItems = By.cssSelector("ul.products li.product");

    // Product title INSIDE product card (list page)
    private By productTitle =
            By.cssSelector("h2.woocommerce-loop-product__title");





}

