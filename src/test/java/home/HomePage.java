package home;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePage extends BaseTest {
    @Test
    public void testHomePage(){
        homepage.isHomePageLoaded();
        Assert.assertTrue(homepage.isHomePageLoaded(), "Home page not loaded");

        System.out.println(homepage.isHomePageLoaded());
    }

}
