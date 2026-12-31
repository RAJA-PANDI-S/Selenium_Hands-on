package Batch_2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
class VerifyPlaceholder {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/text-box");

        WebElement fullName = driver.findElement(By.id("userName"));
        String placeholder = fullName.getAttribute("placeholder");

        System.out.println("Placeholder: " + placeholder);
        if ("Full Name".equals(placeholder)) {
            System.out.println("Placeholder verified");
        } else {
            System.out.println("Placeholder mismatch");
        }

        driver.quit();
    }
}
