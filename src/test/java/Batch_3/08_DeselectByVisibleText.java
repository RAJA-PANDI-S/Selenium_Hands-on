package Batch_3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

class DeselectByVisibleText {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://demoqa.com/select-menu");
            Select cars = new Select(driver.findElement(By.id("cars")));
            cars.selectByVisibleText("Volvo");
            cars.selectByVisibleText("Saab");

            cars.deselectByVisibleText("Volvo");
            cars.getAllSelectedOptions().forEach(option ->
                System.out.println("Still selected: " + option.getText()));
        } finally {
            driver.quit();
        }
    }
}
