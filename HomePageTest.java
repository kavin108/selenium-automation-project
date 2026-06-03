package aurozone;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest {

    @Test
    public void homePageTest() throws Exception {

        WebDriver driver = new ChromeDriver();

        driver.get("https://test.aurazone.shop/");

        Thread.sleep(3000);

        Assert.assertTrue(driver.getTitle().length() > 0);

        driver.quit();
    }
}