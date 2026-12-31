package Batch_2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
class VerifyButtonStatus {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/buttons");

        WebElement doubleClickButton = driver.findElement(By.id("doubleClickBtn"));
        WebElement rightClickButton = driver.findElement(By.id("rightClickBtn"));
        WebElement clickButton = driver.findElement(
            By.xpath("//button[text()='Click Me']")
        );

        System.out.println("Double Click Button Enabled: " + doubleClickButton.isEnabled());
        System.out.println("Right Click Button Enabled: " + rightClickButton.isEnabled());
        System.out.println("Click Me Button Enabled: " + clickButton.isEnabled());

        driver.quit();
    }
}
