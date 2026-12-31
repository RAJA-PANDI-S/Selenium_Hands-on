package Batch_2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
class SelectCheckbox {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/checkboxes");

        WebElement checkbox = driver.findElement(
            By.cssSelector("input[type='checkbox']")
        );
        if (!checkbox.isSelected()) {
            checkbox.click();
        }

        System.out.println("Checkbox Selected: " + checkbox.isSelected());
        driver.quit();
    }
}
