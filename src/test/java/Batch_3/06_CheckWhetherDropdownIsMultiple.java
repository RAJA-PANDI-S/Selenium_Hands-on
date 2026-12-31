package Batch_3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

class CheckWhetherDropdownIsMultiple {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://demoqa.com/select-menu");
            Select singleSelect = new Select(driver.findElement(By.id("oldSelectMenu")));
            Select multiSelect = new Select(driver.findElement(By.id("cars")));

            System.out.println("Old select is multiple: " + singleSelect.isMultiple());
            System.out.println("Cars select is multiple: " + multiSelect.isMultiple());
        } finally {
            driver.quit();
        }
    }
}
