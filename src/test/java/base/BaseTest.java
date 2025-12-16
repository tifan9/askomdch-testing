package base;

import com.askomdch.pages.HomePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseTest {
    protected WebDriver driver;
    private String url = "https://askomdch.com/";
    protected HomePage homePage;

    @BeforeClass
    public void setUp(){
        driver = new ChromeDriver();
        homePage = new HomePage(driver);
        driver.get(url);
    }
    @AfterClass
    public void tearDown(){
        driver.quit();
    }
}
