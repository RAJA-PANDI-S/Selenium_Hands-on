package Batch_2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
class SelectRadioButton {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/radio-button");

        driver.findElement(By.cssSelector("label[for='yesRadio']")).click();
        System.out.println("Yes radio selected");

        driver.quit();
    }
}
