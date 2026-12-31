package Batch_3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

class DeselectByValue {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://demoqa.com/select-menu");
            Select cars = new Select(driver.findElement(By.id("cars")));
            cars.selectByValue("saab");
            cars.selectByValue("opel");

            cars.deselectByValue("saab");
            cars.getAllSelectedOptions().forEach(option ->
                System.out.println(option.getText()));
        } finally {
            driver.quit();
        }
    }
}
