package Batch_3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

class HandleDatePickerInput {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://demoqa.com/date-picker");
            WebElement dateInput = driver.findElement(By.id("datePickerMonthYearInput"));

            dateInput.click();
            dateInput.clear();
            dateInput.sendKeys("12/31/2026");

            System.out.println("Date field value: " + dateInput.getAttribute("value"));
        } finally {
            driver.quit();
        }
    }
}
