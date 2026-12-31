package Batch_2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
class RadioButtonGroup {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/radio-button");

        driver.findElement(By.cssSelector("label[for='yesRadio']")).click();

        WebElement yes = driver.findElement(By.id("yesRadio"));
        WebElement impressive = driver.findElement(By.id("impressiveRadio"));
        WebElement no = driver.findElement(By.id("noRadio"));

        int selectedCount = 0;
        if (yes.isSelected()) selectedCount++;
        if (impressive.isSelected()) selectedCount++;
        if (no.isSelected()) selectedCount++;

        System.out.println("Selected Radio Count: " + selectedCount);
        System.out.println(selectedCount == 1
            ? "Radio group validation passed"
            : "Radio group validation failed");

        driver.quit();
    }
}
