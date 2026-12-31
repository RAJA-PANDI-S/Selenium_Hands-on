package Batch_1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

class WebElementMethods {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/login");

        WebElement username = driver.findElement(By.id("username"));
        username.sendKeys("tomsmith");
        System.out.println("Value: " + username.getAttribute("value"));
        username.clear();
        username.sendKeys("tomsmith");
        System.out.println("Displayed: " + username.isDisplayed());
        System.out.println("Enabled: " + username.isEnabled());
        System.out.println("Text: " + username.getText());

        driver.quit();
    }
}
