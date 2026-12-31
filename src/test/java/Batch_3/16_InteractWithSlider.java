package Batch_3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

class InteractWithSlider {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://demoqa.com/slider");
            WebElement slider = driver.findElement(By.cssSelector("input#slider"));
            System.out.println("Initial value: " + slider.getAttribute("value"));

            new Actions(driver).clickAndHold(slider).moveByOffset(40, 0).release().perform();

            System.out.println("Updated value: " + slider.getAttribute("value"));
        } finally {
            driver.quit();
        }
    }
}
