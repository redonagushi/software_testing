package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
//Menaxhon produktet, sidomos shtimin e tyre në shportë.
public class ProductsPage {

    WebDriver driver;
    WebDriverWait wait;

    public ProductsPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }
//•	Heq reklamat (iframe, adsbygoogle)
//•	Gjen produktin e parë (//a[contains(text(),'Add to cart')])[1]
//•	Scroll-on te produkti (scrollIntoView)
//•	Klikon produktin me JS (bypass overlay)
//•	Klikon “Continue Shopping”
//Ky funksion përdoret kur duam të shtojmë produkt në shportë.

    public void addFirstProductToCart() {

        // Hiq reklamat para klikimit
        ((JavascriptExecutor) driver).executeScript(
                "document.querySelectorAll('iframe, .adsbygoogle, #google_vignette')" +
                        ".forEach(e => e.remove());"
        );
//Tregon rrugën pikë për pikë nga root (html) deri tek elementi.
        /*WebElement addBtn = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.xpath("/html/body/section[2]/div/div/div[2]/div[1]/div[2]/div/div[1]/div[1]/a")
                )
        );*/
//nuk ka rëndësi se ku ndodhet në DOM, as div-et përreth nuk ndikojnë.
//Kërkon input me atribut data-qa="signup-email".Më stabil dhe më i shkurtër për t’u përdorur në test automation.

        WebElement addBtn = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.xpath("(//a[contains(text(),'Add to cart')])[1]")
                )
        );

        // 🔽 SCROLL te produkti (opsional, për demo vizuale)
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", addBtn
        );

        // Kliko me JS (bypass overlay)
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", addBtn);

        // Continue Shopping
        WebElement continueBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[text()='Continue Shopping']")
                )
        );
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", continueBtn);
    }


}
