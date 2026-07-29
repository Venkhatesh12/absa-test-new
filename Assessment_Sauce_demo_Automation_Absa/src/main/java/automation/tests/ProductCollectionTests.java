package automation.tests;

import automation.pages.ProductCollectionPage;
import base.baseclass;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.math.BigDecimal;

public class ProductCollectionTests extends baseclass{

    private WebDriver driver;
    private ProductCollectionPage productsPage;


    @Test
    public void DisplaySevenProducts() {
        int productCount = productsPage.getAllProducts().size();

        Assert.assertEquals(productCount, 7,
                "The product collection should contain 7 products.");
    }

    @Test
    public void DisplayFiveAvailableProducts() {
        long availableProductCount = productsPage.getAvailableProductCount();

        Assert.assertEquals(availableProductCount, 5L,
                "Only products which are not marked Sold Out");
    }

    @Test
    public void CalculateAvailableProductsTotalGreaterThan200() {
        BigDecimal availableProductTotal = productsPage.getAvailableProductTotal();

        Assert.assertTrue(availableProductTotal.compareTo(new BigDecimal("200.00")) > 0,
                "The available-product total should be greater than £200.00, but was £"
                        + availableProductTotal);
    }
}