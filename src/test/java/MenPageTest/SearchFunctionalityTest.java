package MenPageTest;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchFunctionalityTest extends BaseTest {
    @Test
    public void testSearch(){
        var menPage = homepage.clickToMenPage();
       menPage.searchProduct("Shoes");
        Assert.assertTrue(
                menPage.areProductsDisplayed(),
                "No products displayed after valid search"
        );
       menPage.openProductByName("Red Shoes");
       String message= menPage.getErrorMessege();

       System.out.println(message);
    }
}
