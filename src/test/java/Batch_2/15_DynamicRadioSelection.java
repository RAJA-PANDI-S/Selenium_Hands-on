package Batch_2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
class DynamicRadioSelection {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/radio-button");

        String option = "Impressive";
        WebElement radioLabel = driver.findElement(
            By.xpath("//label[normalize-space()='" + option + "']")
        );
        radioLabel.click();

        String inputId = option.equals("Yes") ? "yesRadio" : "impressiveRadio";
        WebElement radioInput = driver.findElement(By.id(inputId));

        System.out.println(option + " Selected: " + radioInput.isSelected());
        driver.quit();
    }
}
