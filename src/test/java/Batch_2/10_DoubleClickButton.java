package Batch_2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
class DoubleClickButton {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/buttons");

        WebElement button = driver.findElement(By.id("doubleClickBtn"));
        new Actions(driver).doubleClick(button).perform();

        String message = driver.findElement(By.id("doubleClickMessage")).getText();
        System.out.println("Message: " + message);

        driver.quit();
    }
}
