package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import pages.Homepage;

public class BaseTest {
    protected WebDriver driver;
    protected Homepage homepage;

    @BeforeClass
    public void setUp(){
        System.setProperty("webdriver.chrome.driver","resources/chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://askomdch.com/");
        homepage = new Homepage(driver);

    }

    @AfterClass
    public void tearDown(){
//        if(driver != null){
//            driver.quit();
//        }

    }

}
