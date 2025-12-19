package Filter;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FilterByPrice extends BaseTest {
    @Test
    public void testFilterPrice(){

    var storePage = homepage.clickStoreMenu();
    storePage.moveSliderButtons();
    storePage.clickFilterButton();
    String priceLable = storePage.getPriceLabel();

        System.out.println(priceLable);

    Assert.assertEquals(priceLable,"Price: $60 — $130","Price Lable it's not updated");

    }
}
