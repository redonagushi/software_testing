package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;



//•	klikon butonat për të shkuar në login, products, cart ose për të dalë nga llogaria
//•	Nuk ka logjikë komplekse, vetëm navigim.
public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void goToLogin() {

        driver.findElement(By.xpath("//a[@href='/login']")).click();
    }

    public void goToProducts() {

        driver.findElement(By.xpath("//a[@href='/products']")).click();
    }

    public void goToCart() {

        driver.findElement(By.xpath("//a[@href='/view_cart']")).click();
    }

    public void logout() {

        driver.findElement(By.xpath("//a[@href='/logout']")).click();
    }
}
