package base;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.time.Duration;

public class BaseTest {

    protected WebDriver driver;
    protected WebDriverWait wait;
    protected static String email;

   //•	Ekzekutohet para testeve
   //•	Inicializon ChromeDriver
   //•	Vendos timeouts
   //•	Maksimizon dritaren
   //•	Hap faqen: "https://automationexercise.com/"
   //•	Fshi reklamat me injectAdShield()
    @BeforeClass
    public void setup() {
        driver = new ChromeDriver(); //objekt Selenium për kontrollin e browser-it
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
        wait = new WebDriverWait(driver, Duration.ofSeconds(5)); //WebDriverWait për të bërë “explicit waits” (pritje deri sa elementi të jetë gati)
        driver.manage().window().maximize();  //përdoret për krijimin e email-it unik në testin e signup

        driver.get("https://automationexercise.com/");    //objekti driver merr faqen web qe do testohet


        // Rifresko që observer të jetë aktiv gjatë gjithë flow (sidomos pas login)
        driver.navigate().refresh();
        injectAdShield();  //Fshi reklamat me injectAdShield()
    }

//•	Heq iframe dhe reklama të Google Ads
//•	Vendos një MutationObserver që i monitoron elementet e reja (reklamat që ngarkohen pas pak sekondash)
    protected void injectAdShield() {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "if (!window.__adShield) {" +
                        " window.__adShield = true;" +

                        " try { window.open = function() { return null; }; } catch(e) {}" +

                        " const kill = function() {" +
                        "   document.querySelectorAll('iframe').forEach(function(i) {" +
                        "     var src = i.src || '';" +
                        "     var id = i.id || '';" +
                        "     if (src.includes('doubleclick') || src.includes('googlesyndication') || " +
                        "         id.startsWith('aswift_') || id.startsWith('google_ads')) {" +
                        "       i.remove();" +
                        "     }" +
                        "   });" +
                        "   var v = document.getElementById('google_vignette'); if (v) v.remove();" +
                        "   document.querySelectorAll('.adsbygoogle').forEach(e => e.remove());" +
                        " };" +

                        " kill();" +
                        " new MutationObserver(kill).observe(document.body, { childList: true, subtree: true });" +
                        "}"
        );
    }
//•	Mbyll browser-in pas testeve
    @AfterClass
    public void tearDown() {

        driver.quit();
    }
}
