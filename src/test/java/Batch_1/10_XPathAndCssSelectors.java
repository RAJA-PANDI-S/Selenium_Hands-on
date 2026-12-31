package Batch_1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

class XPathAndCssSelectors {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/login");

        System.out.println("XPath: " +
            driver.findElement(By.xpath("//input[@id='username']")).getAttribute("id"));
        System.out.println("CSS: " +
            driver.findElement(By.cssSelector("input#username")).getAttribute("id"));
        System.out.println("XPath contains: " +
            driver.findElement(By.xpath("//button[contains(@class,'radius')]")).getText());
        System.out.println("CSS attribute: " +
            driver.findElement(By.cssSelector("input[name='password']")).getAttribute("name"));

        driver.quit();
    }
}
