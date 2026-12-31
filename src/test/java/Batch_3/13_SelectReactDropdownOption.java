package Batch_3;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

class SelectReactDropdownOption {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://demoqa.com/select-menu");
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            wait.until(ExpectedConditions.elementToBeClickable(By.id("withOptGroup"))).click();
            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[contains(@class,'option') and normalize-space()='Group 1, option 1']")))
                .click();

            System.out.println("Selected group option: " +
                driver.findElement(By.id("withOptGroup")).getText());
        } finally {
            driver.quit();
        }
    }
}
