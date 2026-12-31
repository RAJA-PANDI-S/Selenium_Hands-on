package Batch_1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

class CloseVsQuit {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/");
        driver.close(); // Closes the current browser window.

        WebDriver secondDriver = new ChromeDriver();
        secondDriver.get("https://the-internet.herokuapp.com/login");
        secondDriver.quit(); // Closes all windows and ends the WebDriver session.
    }
}
