package demo;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.logging.Level;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import demo.wrappers.Wrappers;

public class TestCases {
        ChromeDriver driver;
        static String prodName1 = "Washing Machine";
        static String prodName2 = "iPhone";
        static String prodName3 = "Coffee Mug";
        Wrappers wrappers = new Wrappers();
        WebDriverWait wait;

        @Test
        public void testCase01() throws InterruptedException {
                driver.get("https://www.flipkart.com/");
                // Thread.sleep(4000);
                driver.findElement(By.xpath("//input[@name=\"q\" and @title=\"Search for Products, Brands and More\"]"))
                                .sendKeys(prodName1);
                driver.findElement(
                                By.xpath("//button[@type=\"submit\" and @title=\"Search for Products, Brands and More\"]"))
                                .click();
                driver.findElement(By.xpath("//*[@id=\"container\"]//div[.=\"Popularity\"]")).click();
                Thread.sleep(5000);
                List<WebElement> ratings = driver.findElements(By.xpath("//*[contains(@id,\"productRating_\")]/div"));
                List<String> ratingList = new ArrayList<>();
                for (WebElement rating : ratings) {
                        ((JavascriptExecutor) driver)
                                        .executeScript("arguments[0].scrollIntoView({behavior: 'auto', block: 'center'});",
                                                        rating);
                        Thread.sleep(500);
                        // System.out.println(rating.getText().trim());
                        Double x = Double.parseDouble(rating.getText().trim());
                        if (x <= 4) {
                                ratingList.add(String.valueOf(x));
                        }
                }
                System.out.println(ratingList);
                System.out.println(ratingList.size());
        }

        @Test
        public void testCase02() throws InterruptedException {
                driver.get("https://www.flipkart.com/");
                // Thread.sleep(4000);
                driver.findElement(By.xpath("//input[@name=\"q\" and @title=\"Search for Products, Brands and More\"]"))
                                .sendKeys(prodName2);
                driver.findElement(
                                By.xpath("//button[@type=\"submit\" and @title=\"Search for Products, Brands and More\"]"))
                                .click();
                Thread.sleep(7000);
                List<WebElement> pDisc1 = driver
                                .findElements(By.xpath(
                                                "//*[@id=\"container\"]//div[@class=\"UkUFwK\" ]/span[contains(.,\"% off\")]"));
                // HashMap<String, String> prod = new HashMap<>();

                for (WebElement pDisc : pDisc1) {
                        ((JavascriptExecutor) driver)
                                        .executeScript("arguments[0].scrollIntoView({behavior: 'auto', block: 'center'});",
                                                        pDisc);
                        Thread.sleep(200);
                        // System.out.println(pDisc.getText().trim());
                        int x = Integer.parseInt(pDisc.getText().trim().replaceAll("[^0-9]", ""));
                        // System.out.println(x);
                        if (x >= 17) {
                                String title = pDisc.findElement(By.xpath("ancestor::div[5]/div[1]/div[1]")).getText();
                                System.out.println(title + " " + x + "%");
                        }
                }
        }

        @Test
        public void testCase03() throws InterruptedException {
                driver.get("https://www.flipkart.com/");
                Thread.sleep(3000);
                try {
                        if (driver.findElements(By.xpath("//div[@class=\"fbDBuK _3CYmv5\"]")).size() > 0) {
                                driver.findElement(By.xpath("//span[@role=\"button\" and @class=\"_30XB9F\"]")).click();
                        }
                } catch (Exception e5) {
                        e5.getStackTrace();
                }
                driver.findElement(By.xpath("//input[@name=\"q\" and @title=\"Search for Products, Brands and More\"]"))
                                .sendKeys(prodName3);
                Thread.sleep(3000);
                driver.findElement(
                                By.xpath("//button[@type=\"submit\" and @title=\"Search for Products, Brands and More\"]"))
                                .click();
                Thread.sleep(5000);
                // About 4 Rating Checkbox
                try {
                        WebElement Rate4checkbox = driver
                                        .findElement(By.xpath("(//*[@id=\"container\"]//div[@class=\"XqNaEv\"])[1]"));
                        wait.until(ExpectedConditions.elementToBeClickable(Rate4checkbox));
                        Rate4checkbox.click();
                        Thread.sleep(5000);
                } catch (Exception e) {
                        e.getStackTrace();
                }
                List<Integer> userRating = new ArrayList<>();
                HashMap<Integer, List<String>> map1 = new HashMap<>();

                // All Prod Divs
                List<WebElement> divProd = driver.findElements(By.xpath(
                                "//*[@id=\"container\"]/div/div[3]/div/div[2]/div[*]/div/div[not(contains(@style,\"display: none\"))]/div[@class=\"slAVV4\"]"));

                for (int i = 1; i <= divProd.size(); i++) {
                        List<String> ImgTitle = new ArrayList<>();
                        ((JavascriptExecutor) driver)
                                        .executeScript("arguments[0].scrollIntoView({behavior: 'auto', block: 'center'});",
                                                        driver.findElement(By.xpath(
                                                                        "(//*[@id=\"container\"]/div/div[3]/div/div[2]/div[*]/div/div[not(contains(@style,\"display: none\"))]/div[@class=\"slAVV4\"])["
                                                                                        + i + "]")));
                        Thread.sleep(200);

                        Integer x1 = Integer.valueOf(driver.findElement(By.xpath(
                                        "(//*[@id=\"container\"]/div/div[3]/div/div[2]/div[*]/div/div[not(contains(@style,\"display: none\"))]/div[@class=\"slAVV4\"])["
                                                        + i + "]//span[@class=\"Wphh3N\"]"))
                                        .getText().trim()
                                        .replaceAll("[^0-9]", ""));
                        // System.out.println("User Review: " + x1);
                        userRating.add(x1);
                        String x2 = driver.findElement(By.xpath(
                                        "(//*[@id=\"container\"]/div/div[3]/div/div[2]/div[*]/div/div[not(contains(@style,\"display: none\"))]/div[@class=\"slAVV4\"])["
                                                        + i + "]//a[@title]"))
                                        .getAttribute("title").trim();
                        // System.out.println("Prod Title: " + x2);

                        String x3 = driver.findElement(By.xpath(
                                        "(//*[@id=\"container\"]/div/div[3]/div/div[2]/div[*]/div/div[not(contains(@style,\"display: none\"))]/div[@class=\"slAVV4\"])["
                                                        + i + "]//img[@loading=\"eager\"]"))
                                        .getAttribute("src");
                        // System.out.println("Prod Image Src: " + x3);
                        ImgTitle.add(x2);
                        ImgTitle.add(x3);
                        map1.put(x1, ImgTitle);
                }
                userRating.sort(Collections.reverseOrder());
                System.out.println(userRating);
                List<Integer> keyList = new ArrayList<>(map1.keySet());
                for (int t = 0; t < 5; t++) {
                        System.out.println(keyList.get(t));
                        System.out.println(map1.get(userRating.get(t)));
                }
                // System.out.println("Top 5 User Review:");

        }

        @BeforeTest
        public void startBrowser() {
                System.setProperty("java.util.logging.config.file", "logging.properties");

                // NOT NEEDED FOR SELENIUM MANAGER
                // WebDriverManager.chromedriver().timeout(30).setup();

                ChromeOptions options = new ChromeOptions();
                LoggingPreferences logs = new LoggingPreferences();

                logs.enable(LogType.BROWSER, Level.ALL);
                logs.enable(LogType.DRIVER, Level.ALL);
                options.setCapability("goog:loggingPrefs", logs);
                options.addArguments("--remote-allow-origins=*");

                System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

                driver = new ChromeDriver(options);

                driver.manage().window().maximize();
                wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        }

        @AfterTest
        public void endTest() {
                driver.close();
                driver.quit();
        }

}