package ProductPage;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductDetailsPage extends BaseTest {
    @Test
    public void testProductDetailPage(){
        var storePage = homepage.clickStoreMenu();
        var firstProduct = storePage.SelectFirstProduct();
         firstProduct.isProductTitleDisplayed();
         firstProduct.clickAddToCart();

       var message = firstProduct.getSuccessfulMessage();
         firstProduct.ViewCart();
         var cartPageTitle = firstProduct.getPageTitle();
         System.out.println(cartPageTitle);
         System.out.println(message);

         Assert.assertEquals(message,"VIEW CART\n" +
                "“Anchor Bracelet” has been added to your cart.");
         Assert.assertTrue(cartPageTitle.contains("Cart"));

    }
}
