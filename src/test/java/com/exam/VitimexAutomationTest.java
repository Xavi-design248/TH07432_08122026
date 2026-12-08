package com.exam;

import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class VitimexAutomationTest {
    private static WebDriver driver;
    private static WebDriverWait wait;
    private static final String TEST_EMAIL = "svtest" + System.currentTimeMillis() + "@gmail.com";
    private static final String TEST_PASSWORD = "Password@123";

    @BeforeAll
    public static void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    @Order(1)
    public void testDangKy() {
        driver.get("https://vitimex.com.vn/account/register");

        WebElement lastNameInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("last_name")));
        lastNameInput.sendKeys("Dinh");

        WebElement firstNameInput = driver.findElement(By.id("first_name"));
        firstNameInput.sendKeys("Minh Dung");

        WebElement emailInput = driver.findElement(By.id("email"));
        emailInput.sendKeys(TEST_EMAIL);

        WebElement passwordInput = driver.findElement(By.id("password"));
        passwordInput.sendKeys(TEST_PASSWORD);

        WebElement submitBtn = driver.findElement(By.cssSelector("input[type='submit'], button[type='submit']"));
        submitBtn.click();

        wait.until(ExpectedConditions.urlContains("vitimex.com.vn"));
        assertTrue(driver.getCurrentUrl().contains("vitimex.com.vn"));
    }

    @Test
    @Order(2)
    public void testDangNhap() {
        driver.get("https://vitimex.com.vn/account/logout");
        driver.get("https://vitimex.com.vn/account/login");

        WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("customer_email")));
        emailInput.sendKeys(TEST_EMAIL);

        WebElement passwordInput = driver.findElement(By.id("customer_password"));
        passwordInput.sendKeys(TEST_PASSWORD);

        WebElement loginBtn = driver.findElement(By.cssSelector("input[type='submit'], button[type='submit']"));
        loginBtn.click();

        wait.until(ExpectedConditions.urlContains("account"));
        assertTrue(driver.getCurrentUrl().contains("account"));
    }

    @AfterAll
    public static void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
