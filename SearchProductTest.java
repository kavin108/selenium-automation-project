package aurozone;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class SearchProductTest {

    @Test
    public void searchTest() throws Exception {

        WebDriver driver = new ChromeDriver();

        driver.get("https://test.aurazone.shop/products");

        Thread.sleep(5000);

        driver.findElement(
            By.cssSelector("input[placeholder='Search products...']"))
            .sendKeys("Lunar");

        driver.findElement(
            By.xpath("//button[text()='Search']"))
            .click();

        Thread.sleep(3000);

        driver.quit();
    }
}