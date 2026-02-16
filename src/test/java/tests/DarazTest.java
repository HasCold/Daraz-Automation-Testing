package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.ProductPage;

public class DarazTest extends BaseTest {

    @Test
    public void testDarazAutomation() {

        HomePage home = new HomePage(driver);

        // 1️⃣ Search electronics
        home.searchProduct("electronics");

        // 2️⃣ Apply brand filter
        home.applyBrandFilter();

        // 3️⃣ Apply price filter
        home.applyPriceFilter("500", "5000");

        // 4️⃣ Count products
        int count = home.getProductCount();
        Assert.assertTrue(count > 0, "No products found!");

        // 5️⃣ Open first product
        home.openFirstProduct();

        // 6️⃣ Verify free shipping
        ProductPage product = new ProductPage(driver);
        Assert.assertTrue(product.isFreeShippingAvailable(),
                "Free Shipping not available!");
    }
}
