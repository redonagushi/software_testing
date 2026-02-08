package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.*;

import java.time.Duration;

//Kjo është klasa me testet actuale
public class AutomationExerciseTest extends BaseTest {

    HomePage home;
    LoginSignUpPage loginSignUp;
    ProductsPage products;
    CartPage cart;

    @BeforeClass
    public void setupPages() {
        home = new HomePage(driver);
        loginSignUp = new LoginSignUpPage(driver, wait);
        products = new ProductsPage(driver, wait);
        cart = new CartPage(driver, wait);

        // Krijojmë email unik për user-in
        email = "koli123" + System.currentTimeMillis() + "@gmail.com";
    }


    // ================= TEST 1 – Signup + Login =================
    //krijon një përdorues të ri dhe logon
    @Test(priority = 1)
    public void signupAndLoginTest() {
        home.goToLogin();

        loginSignUp.startSignup("Redon", email);
        loginSignUp.completeSignup("Redon", "12345678");

        Assert.assertTrue(loginSignUp.isAccountCreated());
        loginSignUp.clickContinue();

        Assert.assertTrue(loginSignUp.isUserLoggedIn());
    }


    // ================= TEST 2 – Login me user ekzistues =================
    //logon me user ekzistues
    @Test(priority = 2)
    public void loginTest() {

        home.logout();
        home.goToLogin();


        loginSignUp.login(email, "12345678");

        Assert.assertTrue(loginSignUp.isUserLoggedIn());

    }


    // ================= TEST 3 – Add Product to Cart =================
    //shton produkt në shportë
    @Test(priority = 3)
    public void addProductToCartTest() {
        ensureLoggedIn();


        home.goToProducts();
        products.addFirstProductToCart();
        home.goToCart();

        Assert.assertTrue(cart.isProductInCart(), "Produkti nuk është në shportë!");
    }

    // ================= TEST 4 – Checkout =================
    //kontrollon checkout dhe të dhënat e produktit
    @Test(priority = 4)
    public void checkoutTest() {
        ensureLoggedIn();

        home.goToCart();

        // Nëse shporta është bosh, shtojmë produkt
        if (!cart.isProductInCart()) {
            home.goToProducts();
            products.addFirstProductToCart();
            home.goToCart();
        }

        cart.proceedToCheckout();
        cart.verifyCheckoutDetails();
    }

    // ================= TEST 5 – Logout =================
    //log out dhe verifikon që login button shfaqet
    @Test(priority = 5)
    public void logoutTest() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//a[@href='/logout']")
                ))
                .click();
    }


    // ================= METODË NDËRHYRËSE – Login nëse nuk është loguar =================
    //•	Kontrollon nëse përdoruesi është loguar, nëse jo logon automatikisht
    //•	Siguron që testet që kërkojnë login nuk dështojnë
    private void ensureLoggedIn() {
        try {
            // Kontrollojmë nëse elementi 'Logged in as' ekziston
            if (!loginSignUp.isUserLoggedIn()) {
                home.goToLogin();
                loginSignUp.login(email, "12345678");
            }
        } catch (Exception e) {
            // Në rast të gabimeve, përpiqemi përsëri
            home.goToLogin();
            loginSignUp.login(email, "12345678");
        }
    }
}
