package Batch_2;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
class SelectParticularCheckbox {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/checkboxes");

        List<WebElement> checkboxes = driver.findElements(
            By.cssSelector("input[type='checkbox']")
        );

        // Select the second checkbox (index 1).
        WebElement checkbox = checkboxes.get(1);
        if (!checkbox.isSelected()) {
            checkbox.click();
        }

        System.out.println("Second Checkbox Selected: " + checkbox.isSelected());
        driver.quit();
    }
}
