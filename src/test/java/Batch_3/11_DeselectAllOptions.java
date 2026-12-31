package Batch_3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

class DeselectAllOptions {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://demoqa.com/select-menu");
            Select cars = new Select(driver.findElement(By.id("cars")));
            cars.selectByVisibleText("Volvo");
            cars.selectByValue("saab");
            System.out.println("Before: " + cars.getAllSelectedOptions().size());

            cars.deselectAll();
            System.out.println("After: " + cars.getAllSelectedOptions().size());
        } finally {
            driver.quit();
        }
    }
}
