package Cart;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;

public class CartPageTest extends BaseTest {
    @Test
    public void testCartPage(){
        var storePage = homepage.clickStoreMenu();
        storePage.isStorePageLoaded();
        storePage.clickOneItem();
        storePage.clickViewCart();
        String expectedUrl = "https://askomdch.com/cart/";
        String actualUrl = driver.getCurrentUrl();
        Assert.assertEquals(actualUrl,expectedUrl,"CartPage is not displayed");

    }
}
