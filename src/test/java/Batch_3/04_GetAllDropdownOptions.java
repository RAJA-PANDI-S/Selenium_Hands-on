package Batch_3;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

class GetAllDropdownOptions {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://the-internet.herokuapp.com/dropdown");
            Select select = new Select(driver.findElement(By.id("dropdown")));
            List<WebElement> options = select.getOptions();

            System.out.println("Option count: " + options.size());
            for (WebElement option : options) {
                System.out.println(option.getText() + " | value=" + option.getAttribute("value"));
            }
        } finally {
            driver.quit();
        }
    }
}
