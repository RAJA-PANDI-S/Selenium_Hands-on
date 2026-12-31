package Batch_2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
class DisabledReadonlyFields {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/text-box");

        WebElement fullName = driver.findElement(By.id("userName"));

        System.out.println("Enabled: " + fullName.isEnabled());
        System.out.println("Read Only: " + fullName.getAttribute("readonly"));
        System.out.println("Disabled: " + fullName.getAttribute("disabled"));

        // DemoQA's Full Name field is editable. These checks inspect its current state.
        driver.quit();
    }
}
