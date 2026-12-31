package Batch_2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
class CheckboxUsingLabel {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/checkbox");

        // Expand the Home node.
        driver.findElement(By.cssSelector("button[title='Toggle']")).click();

        // Select Desktop using its visible label.
        driver.findElement(
            By.xpath("//span[@class='rct-title' and normalize-space()='Desktop']")
        ).click();

        System.out.println("Desktop checkbox selected");
        driver.quit();
    }
}
