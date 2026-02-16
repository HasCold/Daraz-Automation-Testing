package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ProductPage {

    WebDriver driver;
    WebDriverWait wait;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    By freeShippingText = By.xpath("//*[contains(text(),'Free Shipping')]");

    public boolean isFreeShippingAvailable() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(freeShippingText));
            return driver.findElement(freeShippingText).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
