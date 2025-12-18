package Checkout;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProceedToCheckoutTest extends BaseTest {
    @Test
    public void testProceedToCheck(){
       var storePage= homepage.clickStoreMenu();
       storePage.clickAddToCart();
       var viewCart = storePage.clickViewCart();
       viewCart.viewCartPage();
       //viewCart.isCartNotEmpty();
        var checkOut = viewCart.proceedToCheckout();
       checkOut.fillBillingDetails();
       checkOut.placeOrder();
       String message = checkOut.getSuccessfulMessage();
       System.out.println(message);
        Assert.assertEquals(message,"Thank you. Your order has been received.",
                "You're not able to place order");


    }
}
