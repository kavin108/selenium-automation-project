package aurozone;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class WishlistTest {

    @Test
    public void wishlistTest() throws Exception {

        WebDriver driver = new ChromeDriver();

        driver.get("https://test.aurazone.shop/products");

        Thread.sleep(5000);

        driver.findElement(
            By.xpath("(//*[name()='svg' and contains(@class,'lucide-heart')])[1]"))
            .click();

        Thread.sleep(3000);

        driver.quit();
    }
}