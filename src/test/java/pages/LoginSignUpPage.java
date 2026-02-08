package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

//Menaxhon të gjitha veprimet e login dhe signup
public class LoginSignUpPage {

    WebDriver driver;
    WebDriverWait wait;



    public LoginSignUpPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    // ================= LOGIN =================
    //	Shkruan email & password
    //	Klikon butonin Login (me JS për të shmangur reklamat)

    public void login(String email, String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("email")));
        driver.findElement(By.name("email")).sendKeys(email);
        driver.findElement(By.name("password")).sendKeys(password);

        WebElement loginBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Login']"))
        );
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", loginBtn);
    }

    // ================= START SIGNUP =================
    //	Plotëson emrin dhe email-in për signup
    //	Klikon butonin Signup
    public void startSignup(String name, String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("name")));
        driver.findElement(By.name("name")).sendKeys(name);
        driver.findElement(By.xpath("//input[@data-qa='signup-email']")).sendKeys(email);

        WebElement signupBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Signup']"))
        );
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", signupBtn);
    }

    // ================= COMPLETE SIGNUP =================
    //	Plotëson formularin e detajuar të regjistrimit (date of birth, address, country…)
    //	Klikon “Create Account”

    public void completeSignup(String name, String password) {

        wait.until(ExpectedConditions.elementToBeClickable(By.id("id_gender1"))).click();
        driver.findElement(By.id("password")).sendKeys(password);

        new Select(driver.findElement(By.id("days"))).selectByValue("10");
        new Select(driver.findElement(By.id("months"))).selectByVisibleText("May");
        new Select(driver.findElement(By.id("years"))).selectByValue("1998");

        driver.findElement(By.id("first_name")).sendKeys(name);
        driver.findElement(By.id("last_name")).sendKeys("Test");
        driver.findElement(By.id("address1")).sendKeys("Tirane");
        driver.findElement(By.id("country")).sendKeys("Canada");
        driver.findElement(By.id("state")).sendKeys("ON");
        driver.findElement(By.id("city")).sendKeys("Toronto");
        driver.findElement(By.id("zipcode")).sendKeys("1001");
        driver.findElement(By.id("mobile_number")).sendKeys("0691234567");

        WebElement createBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//button[@data-qa='create-account']"))
        );
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", createBtn);

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//b[text()='Account Created!']")
        ));
    }

    // ================= CONTINUE AFTER SIGNUP =================
    //	Klikon butonin “Continue” pas krijimit të llogarisë
    //	Kontrollon që përdoruesi është loguar

    public void clickContinue() {
        WebElement continueBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//a[@data-qa='continue-button']"))
        );
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", continueBtn);

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//a[contains(text(),'Logged in as')]")
        ));
    }

    // ================= VERIFICATIONS =================
    //	Kontrollon nëse elementi “Logged in as” ose “Account Created!” është vizibil
    public boolean isUserLoggedIn() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//a[contains(text(),'Logged in as')]")
        )).isDisplayed();
    }
//Khen Account Created! nese krijuar
    public boolean isAccountCreated() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//b[text()='Account Created!']")
        )).isDisplayed();
    }
}
