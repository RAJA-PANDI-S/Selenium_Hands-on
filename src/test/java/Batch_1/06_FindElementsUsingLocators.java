package Batch_1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

class FindElementsUsingLocators {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/login");

        System.out.println(driver.findElement(By.id("username")).getAttribute("name"));
        System.out.println(driver.findElement(By.name("password")).getAttribute("type"));
        System.out.println(driver.findElement(By.className("radius")).getText());
        System.out.println(driver.findElement(By.tagName("h2")).getText());
        System.out.println(driver.findElement(By.cssSelector("#username")).getAttribute("id"));
        System.out.println(driver.findElement(By.xpath("//*[@id='password']")).getAttribute("id"));
        System.out.println(driver.findElement(By.linkText("Elemental Selenium")).getText());
        System.out.println(driver.findElement(By.partialLinkText("Elemental")).getText());

        driver.quit();
    }
}
