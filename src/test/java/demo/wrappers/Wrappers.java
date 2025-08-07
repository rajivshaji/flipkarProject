package demo.wrappers;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Wrappers {

    private WebDriver driver;
    private WebDriverWait wait;

    public Wrappers() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    public void clickObj(By loca1) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(loca1));
            driver.findElement(loca1).click();
        } catch (Exception e1) {
            e1.getStackTrace();
        }
    }

    public void setTextObj(By loca1, String text1) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(loca1));
            driver.findElement(loca1).sendKeys(text1);
        } catch (Exception e1) {
            e1.getStackTrace();
        }
    }

    public String getTextObj(By loca1) {
        String x = "";
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(loca1));
            x = driver.findElement(loca1).getText();

        } catch (Exception e1) {
            e1.getStackTrace();
        }
        return x;
    }
    public int getSize(By loca1) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        return driver.findElements(loca1).size();
    }

    public void waitForPageLoad() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until((ExpectedCondition<Boolean>) wd -> ((JavascriptExecutor) wd)
                .executeScript("return document.readyState").equals("complete"));
    }
}
