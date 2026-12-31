package Batch_3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

class SelectByIndex {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://the-internet.herokuapp.com/dropdown");
            Select select = new Select(driver.findElement(By.id("dropdown")));

            // Index 0 is the placeholder; index 2 selects Option 2.
            select.selectByIndex(2);
            System.out.println("Selected: " + select.getFirstSelectedOption().getText());
        } finally {
            driver.quit();
        }
    }
}
