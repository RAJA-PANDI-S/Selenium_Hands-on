package Batch_2;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
class VerifyAllCheckboxes {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/checkboxes");

        List<WebElement> checkboxes = driver.findElements(
            By.cssSelector("input[type='checkbox']")
        );

        boolean allSelected = true;
        for (WebElement checkbox : checkboxes) {
            if (!checkbox.isSelected()) {
                allSelected = false;
                break;
            }
        }

        System.out.println("Are all checkboxes selected? " + allSelected);
        driver.quit();
    }
}
