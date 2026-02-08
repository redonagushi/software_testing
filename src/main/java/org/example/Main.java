package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

//Versioni më minimal për të parë faqen manualisht.
//•	Thjesht hap faqen
//•	Browser-i nuk mbyllet automatikisht
//•	Nuk ka test, vetëm për demo
public class Main {
    public static void main(String[] args) {

        System.setProperty("webdriver.chrome.driver","C:\\Users\\User\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://automationexercise.com/");


        // Programi NUK mbyllet vetë
        // Browser-i mbyllet vetëm kur e mbyll manualisht
    }
}