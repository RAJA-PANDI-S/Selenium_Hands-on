package Batch_2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
class VerifyRadioButton {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/radio-button");

        WebElement yesRadio = driver.findElement(By.id("yesRadio"));
        driver.findElement(By.cssSelector("label[for='yesRadio']")).click();

        System.out.println("Yes Selected: " + yesRadio.isSelected());
        driver.quit();
    }
}
