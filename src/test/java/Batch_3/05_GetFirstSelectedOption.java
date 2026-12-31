package Batch_3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

class GetFirstSelectedOption {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://the-internet.herokuapp.com/dropdown");
            Select select = new Select(driver.findElement(By.id("dropdown")));
            select.selectByVisibleText("Option 1");

            System.out.println("Selected option: " +
                select.getFirstSelectedOption().getText());
        } finally {
            driver.quit();
        }
    }
}
