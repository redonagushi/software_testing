package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class CartPage {

    WebDriver driver;
    WebDriverWait wait;

    public CartPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    // • Kontrollon nëse produkti është në shportë
    public boolean isProductInCart() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.className("cart_product"))
        ).isDisplayed();
    }

    // • Klikon butonin “Proceed to Checkout”
    public void proceedToCheckout() {
        By btn = By.xpath("//a[contains(text(),'Proceed To Checkout')]");

        // 1) prit që butoni të jetë i dukshëm (jo vetëm i pranishëm)
        wait.until(ExpectedConditions.visibilityOfElementLocated(btn));

        // 2) hiq ads/overlay që e bllokojnë click
        removeAdsAndOverlays();

        // 3) scroll në qendër (shmang click jashtë viewport)
        WebElement el = wait.until(ExpectedConditions.presenceOfElementLocated(btn));
        scrollToCenter(el);

        // 4) provo klik normal, pastaj fallback me JS click
        try {
            wait.until(ExpectedConditions.elementToBeClickable(el)).click();
        } catch (WebDriverException e) {
            // provo edhe një herë pasi heqim overlay-t (shpesh dalin prapë)
            removeAdsAndOverlays();
            scrollToCenter(el);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
        }
    }

    private void scrollToCenter(WebElement el) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center', inline:'nearest'});", el
        );
    }

    private void removeAdsAndOverlays() {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Heq iframe reklama + overlay tipikë
        js.executeScript(
                "document.querySelectorAll(" +
                        "'iframe[id^=\"aswift\"], iframe[id^=\"google_ads\"], iframe[src*=\"doubleclick\"], iframe[src*=\"googlesyndication\"]," +
                        "div[class*=\"overlay\"], div[id*=\"overlay\"], div[class*=\"modal\"], .modal, .modal-backdrop'" +
                        ").forEach(e => e.remove());"
        );

        // Dalje nga iframe nëse ndodhesh brenda tij
        try { driver.switchTo().defaultContent(); } catch (Exception ignored) {}
    }

    // • Kontrollon që emri, çmimi dhe sasia e produktit janë të saktë
    public void verifyCheckoutDetails() {
        String name = driver.findElement(By.className("cart_description")).getText();
        String price = driver.findElement(By.className("cart_price")).getText();
        String quantity = driver.findElement(By.className("cart_quantity")).getText();

        Assert.assertTrue(name.contains("Blue Top"), "Emri i produktit nuk është i saktë");
        Assert.assertEquals(price, "Rs. 500", "Çmimi nuk është i saktë");
        Assert.assertEquals(quantity, "1", "Sasia nuk është e saktë");
    }
}
