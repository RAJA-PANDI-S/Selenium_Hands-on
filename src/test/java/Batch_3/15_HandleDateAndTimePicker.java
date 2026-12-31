package Batch_3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

class HandleDateAndTimePicker {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://demoqa.com/date-picker");
            WebElement dateTimeInput = driver.findElement(By.id("dateAndTimePicker"));

            dateTimeInput.click();
            dateTimeInput.sendKeys("December 31, 2026 10:30 AM");

            System.out.println("Date/time field value: " +
                dateTimeInput.getAttribute("value"));
        } finally {
            driver.quit();
        }
    }
}
