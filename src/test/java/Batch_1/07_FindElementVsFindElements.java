package Batch_1;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

class FindElementVsFindElements {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/");

        WebElement firstLink = driver.findElement(By.tagName("a"));
        System.out.println("First link: " + firstLink.getText());

        List<WebElement> allLinks = driver.findElements(By.tagName("a"));
        System.out.println("Total links: " + allLinks.size());
        for (WebElement link : allLinks) {
            System.out.println(link.getText());
        }
        driver.quit();
    }
}
