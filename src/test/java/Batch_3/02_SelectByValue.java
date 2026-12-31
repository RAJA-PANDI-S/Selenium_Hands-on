package Batch_3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

class SelectByValue {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://the-internet.herokuapp.com/dropdown");
            Select select = new Select(driver.findElement(By.id("dropdown")));

            select.selectByValue("1");
            System.out.println("Selected: " + select.getFirstSelectedOption().getText());
        } finally {
            driver.quit();
        }
    }
}
