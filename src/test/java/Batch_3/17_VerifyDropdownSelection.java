package Batch_3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

class VerifyDropdownSelection {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://the-internet.herokuapp.com/dropdown");
            Select select = new Select(driver.findElement(By.id("dropdown")));
            select.selectByVisibleText("Option 2");

            String actual = select.getFirstSelectedOption().getText();
            String expected = "Option 2";

            if (actual.equals(expected)) {
                System.out.println("PASS: Expected option is selected.");
            } else {
                System.out.println("FAIL: Expected " + expected + " but found " + actual);
            }
        } finally {
            driver.quit();
        }
    }
}
