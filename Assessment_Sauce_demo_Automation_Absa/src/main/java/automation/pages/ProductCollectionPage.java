package automation.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.List;

public class ProductCollectionPage {

    private static  String URL = "https://sauce-demo.myshopify.com/collections/all";

    
    private  By productLinks = By.cssSelector("a[href*='/products/']");
    private  WebDriver driver;
    private  WebDriverWait wait;

    public ProductCollectionPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get(URL);
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productLinks));
    }

    public List<WebElement> getAllProducts() {
        return driver.findElements(productLinks);
    }

    public long getAvailableProductCount() {
        return getAllProducts().stream()
                .filter(product -> !isSoldOut(product))
                .count();
    }

    public BigDecimal getAvailableProductTotal() {
        return getAllProducts().stream()
                .filter(product -> !isSoldOut(product))
                .map(this::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public boolean isSoldOut(WebElement product) {
        return product.getText().toLowerCase().contains("sold out");
    }

    private BigDecimal getPrice(WebElement product) {
        String productText = product.getText();

       
        String priceText = productText.replaceAll("(?s).*?([0-9]+(?:\\.[0-9]{2})?)\\s*$", "$1");

        return new BigDecimal(priceText);
    }
}
