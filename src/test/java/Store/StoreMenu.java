package Store;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class StoreMenu extends BaseTest {
    @Test
    public void testStoreMenu(){
        var storePage = homepage.clickStoreMenu();
        storePage.isStorePageLoaded();
        Assert.assertTrue(storePage.isStorePageLoaded(),"Store Page is not loaded");

//        storePage.clickAddToCarts();
//        storePage.viewCarts();


    }
}
