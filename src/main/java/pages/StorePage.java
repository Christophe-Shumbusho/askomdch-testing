package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.List;
import java.util.stream.Collectors;


import java.time.Duration;
import java.util.List;
import java.util.Objects;

public class StorePage {
    WebDriver driver;
    private final WebDriverWait wait;
    private  final By firstProduct = By.className("woocommerce-loop-product__title");
    private final By productList = By.className("woocommerce");
    private By searchInput = By.cssSelector("input[type='search']");
    private By searchButton = By.cssSelector("button[value='Search']");
    private By noResultsMsg = By.cssSelector("div.ast-woocommerce-container p");
    private By productItems = By.cssSelector("ul.products li.product");
    private By productTitle = By.cssSelector("h2.woocommerce-loop-product__title");
    private By selectCategory = By.id("product_cat");
    private By addToCart_1 = By.cssSelector("a[data-product_id ='1206']");
    private By addToCart_2 = By.cssSelector("a[data-product_id ='1193']");
    private By viewCart = By.cssSelector("a[href ='https://askomdch.com/cart/']");


   private By leftSlider = By.xpath("//*[@id=\"woocommerce_price_filter-3\"]/form/div/div[1]/span[1]");
   private By rightSlider = By.xpath("//*[@id=\"woocommerce_price_filter-3\"]/form/div/div[1]/span[2]");
   private By filterButton = By.cssSelector("button[class ='button']");
   private By price_label = By.cssSelector("div.price_label");


    public StorePage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void moveSliderButtons(){

        WebElement sliderBar = driver.findElement(By.className("price_slider"));
        int sliderWidth = sliderBar.getSize().width;

        int minValue = 10;
        int maxValue = 150;
        double pixelsPerUnit = (double)sliderWidth / (maxValue - minValue);

        int targetLeftValue = 60;
        int targetRightValue = 130;

        int leftOffset = (int)((targetLeftValue - minValue) * pixelsPerUnit);
        int rightOffset = (int)((maxValue - targetRightValue) * pixelsPerUnit);

        Actions actions = new Actions(driver);
        WebElement left = driver.findElement(leftSlider);
        WebElement right = driver.findElement(rightSlider);

        actions.dragAndDropBy(left, leftOffset, 0).perform();
        actions.dragAndDropBy(right, -rightOffset, 0).perform();
    }

    public void clickFilterButton(){
        driver.findElement(filterButton).click();
    }
    public String getPriceLabel() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(price_label)).getText();
    }



//    public String getSliderResultText(){
//        return driver.findElement(By.xpath("//*[@id="main"]/div/p")).getText();
//    }

    public void clickAddToCart(){
        driver.findElement(addToCart_1).click();
        driver.findElement(addToCart_2).click();

    }
    public void clickOneItem(){
        driver.findElement(addToCart_1).click();
    }
    public CartPage clickViewCart(){
        wait.until(ExpectedConditions.elementToBeClickable(viewCart)).click();
        return new CartPage(driver);
    }




    public boolean isStorePageLoaded(){
       return  wait.until(ExpectedConditions.visibilityOfElementLocated(productList))
               .isDisplayed();
    }

    public ProductDetailPage SelectFirstProduct(){
        wait.until(ExpectedConditions.elementToBeClickable(firstProduct)).click();
        return new ProductDetailPage(driver);
    }
    public void searchProduct(String keyword) {
        WebElement input =
                wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput));
        input.clear();
        input.sendKeys(keyword);
        driver.findElement(searchButton).click();
    }
    public boolean areProductsDisplayed() {
        return !wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productItems)).isEmpty();
    }
    public void openProductByName(String productName) {
        List<WebElement> productItem =
                wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productItems));

        assert productItem != null;
        for (WebElement product : productItem) {
            String title = product.findElement(productTitle).getText().trim();

            if (title.equalsIgnoreCase(productName)) {
                System.out.println(product.getText());
                product.click();
                return;
            }
        }

        throw new RuntimeException("Product not found on Store page: " + productName);
    }
   public String getErrorMessege() {
        return Objects.requireNonNull(wait.until(ExpectedConditions.visibilityOfElementLocated(noResultsMsg)))
                .getText();
    }
    public BrowserProductByCategories clickBrowser(){
        driver.findElement(selectCategory).click();
        return new BrowserProductByCategories(driver);
    }


}
