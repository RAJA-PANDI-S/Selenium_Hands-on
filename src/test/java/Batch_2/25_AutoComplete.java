package Batch_2;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
class AutoComplete {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/auto-complete");

        WebElement input = driver.findElement(By.id("autoCompleteMultipleInput"));
        input.sendKeys("Red");

        List<WebElement> suggestions = driver.findElements(
            By.cssSelector(".auto-complete__option")
        );

        for (WebElement suggestion : suggestions) {
            System.out.println(suggestion.getText());
            if (suggestion.getText().equals("Red")) {
                suggestion.click();
                break;
            }
        }

        System.out.println("Suggestion selection attempted");
        driver.quit();
    }
}
