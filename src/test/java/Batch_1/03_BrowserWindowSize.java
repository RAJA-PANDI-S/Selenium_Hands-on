package Batch_1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

class BrowserWindowSize {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/");
        driver.manage().window().maximize();
        System.out.println("Browser maximized");
        driver.manage().window().minimize();
        System.out.println("Browser minimized");
        driver.manage().window().fullscreen();
        System.out.println("Browser fullscreen");
        driver.quit();
    }
}
