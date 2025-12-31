package Account;

import base.BaseTest;
import org.testng.annotations.Test;

public class RegisterTest extends BaseTest {
    @Test
    public void testCustomerCanRegister(){
     var registerPage =  homepage.accessRegisterForm();
     registerPage.setUserName("Christokkk");
     registerPage.setEmailAddress("christokkk@yopmail.com");
     registerPage.setPassword("christophe");
     registerPage.clickRegisterButton();
    }
}
