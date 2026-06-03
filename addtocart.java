package AddToCartTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class addtocart {



    @Test
    public void addToCartTest() throws Exception {

        WebDriver driver = new ChromeDriver();

        driver.get("https://test.aurazone.shop/products");

        Thread.sleep(5000);

        // Open product (example product)
        driver.findElement(
            By.cssSelector("img[alt='Lunar Glide']")
        ).click();

        Thread.sleep(3000);

        // Click Add to Cart button (BEST LOCATOR)
        driver.findElement(
            By.xpath("//button[contains(text(),'Add to Cart')]")
        ).click();

        Thread.sleep(3000);

        driver.quit();
    }
}