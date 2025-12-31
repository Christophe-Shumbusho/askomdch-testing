package Account;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    @Test
    public void testLoginTest(){
        var loginForm = homepage.accessLoginForm();
        loginForm.setEmailOrUserName("christokkk@yopmail.com");
        loginForm.setPasswordField("christophe");
        loginForm.clickLoginButton();
        String message = loginForm.getSuccessfullMessage();
        System.out.println(message);

        Assert.assertEquals( message,"Hello Christokkk (not Christokkk? Log out)",
                "Customer can not login");
    }
}
