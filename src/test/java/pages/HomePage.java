package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class HomePage {

    WebDriver driver;
    WebDriverWait wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    By searchBox = By.name("q");
    By brandFilterSamsung = By.xpath("//label[contains(text(),'Samsung')]");
    By priceMin = By.xpath("//input[@placeholder='Min']");
    By priceMax = By.xpath("//input[@placeholder='Max']");
    By priceApply = By.xpath("//button[contains(text(),'Apply')]");
    By firstProduct = By.cssSelector(".Bm3ON");

    public void searchProduct(String product) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
        WebElement box = driver.findElement(searchBox);

        box.clear();
        box.sendKeys(product + Keys.ENTER);   // 🔹 ENTER se search chalana
    }

    public void applyBrandFilter() {
        // Scroll down first
        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("window.scrollBy(0,2000)");
        // Wait 2 seconds for filters to load
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Updated locator (more flexible)
        By.xpath("//*[contains(text(),'Samsung')]");

        wait.until(ExpectedConditions.elementToBeClickable(brandFilterSamsung));
        driver.findElement(brandFilterSamsung).click();
    }

    public void applyPriceFilter(String min, String max) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(priceMin));
        driver.findElement(priceMin).clear();
        driver.findElement(priceMin).sendKeys(min);

        driver.findElement(priceMax).clear();
        driver.findElement(priceMax).sendKeys(max);

        wait.until(ExpectedConditions.elementToBeClickable(priceApply));
        driver.findElement(priceApply).click();
    }

    public int getProductCount() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstProduct));
        return driver.findElements(firstProduct).size();
    }

    public void openFirstProduct() {
        wait.until(ExpectedConditions.elementToBeClickable(firstProduct));
        driver.findElements(firstProduct).getFirst().click();
    }
}

