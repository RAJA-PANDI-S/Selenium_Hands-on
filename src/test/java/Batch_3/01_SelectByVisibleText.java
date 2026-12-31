package Batch_3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

class SelectByVisibleText {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://the-internet.herokuapp.com/dropdown");
            WebElement dropdown = driver.findElement(By.id("dropdown"));
            Select select = new Select(dropdown);

            select.selectByVisibleText("Option 2");
            System.out.println("Selected: " + select.getFirstSelectedOption().getText());
        } finally {
            driver.quit();
        }
    }
}
