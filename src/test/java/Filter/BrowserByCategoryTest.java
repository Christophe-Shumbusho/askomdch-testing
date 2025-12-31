package Filter;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class BrowserByCategoryTest extends BaseTest {
    @Test
    public void testCategorySelect(){
       var storePage =  homepage.clickStoreMenu();
       var browserByCategory = storePage.clickBrowser();
       browserByCategory.findDropDownElement();
       browserByCategory.selectFromDropdown("Men  (7)");
       browserByCategory.getSelectedOptions();
       List<String> selectedOption = browserByCategory.getSelectedOptions();

       System.out.println(selectedOption);

        Assert.assertEquals(browserByCategory.getSelectedOptions().toString(),
                "[Men  (7)]","Selected option is not displayed");


    }
}
