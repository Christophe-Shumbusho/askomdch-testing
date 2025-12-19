package ProductPage;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UpdateQuantity extends BaseTest {
    @Test
    public void testUpdateQuantity(){
        var storePage = homepage.clickStoreMenu();
        storePage.clickOneItem();
        var cart = storePage.clickViewCart();
         cart.viewCartPage();

        double result = cart.updateProductQuantity("3");
        Assert.assertEquals(result,105.0, "Quantity is not updated");
    }
}
