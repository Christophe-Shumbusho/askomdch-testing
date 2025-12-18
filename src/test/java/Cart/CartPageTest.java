package Cart;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.CartPage;

public class CartPageTest extends BaseTest {
    @Test
    public void testCartPage(){
        var storePage = homepage.clickStoreMenu();
        storePage.isStorePageLoaded();


    }
}
