package Batch_2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
class SelectMultipleCheckboxes {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/checkbox");

        // Expand the Home node.
        driver.findElement(By.cssSelector("button[title='Toggle']")).click();

        String[] options = {"Desktop", "Documents"};

        for (String option : options) {
            driver.findElement(
                By.xpath("//span[@class='rct-title' and normalize-space()='"
                    + option + "']")
            ).click();
            System.out.println(option + " selected");
        }

        driver.quit();
    }
}
