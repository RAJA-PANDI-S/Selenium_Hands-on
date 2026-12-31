package Batch_1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

class VerifyElementProperties {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/login");

        WebElement username = driver.findElement(By.id("username"));
        System.out.println("Displayed: " + username.isDisplayed());
        System.out.println("Enabled: " + username.isEnabled());
        System.out.println("Selected: " + username.isSelected());
        System.out.println("Tag: " + username.getTagName());
        System.out.println("Attribute type: " + username.getAttribute("type"));

        driver.quit();
    }
}
