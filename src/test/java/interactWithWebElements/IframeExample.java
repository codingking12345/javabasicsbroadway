package interactWithWebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class IframeExample {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://practice-automation.com/iframes/");
        driver.switchTo().frame("iframe-1");

        WebElement apiButton = driver.findElement(By.xpath("//a[text()='API']"));
        apiButton.click();

        driver.switchTo().defaultContent();

        driver.switchTo().frame("bottom-iframe");
        WebElement documentButton = driver.findElement(By.xpath("//span[text()='Documentation']"));
        documentButton.click();
    }
}
