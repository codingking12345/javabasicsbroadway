package interactWithWebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class AutomationDemoSite {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://demo.automationtesting.in/Frames.html");

        WebElement iFrame = driver.findElement(By.xpath("//a[text()='Iframe with in an Iframe']"));
        iFrame.click();

        WebElement iframe1 = driver.findElement(By.xpath("//div[@id='Multiple']/iframe"));
        driver.switchTo().frame(iframe1);

        WebElement iframe2 = driver.findElement(By.xpath("//div[@class='iframe-container']/iframe"));
        driver.switchTo().frame(iframe2);

        WebElement myName1 = driver.findElement(By.tagName("input"));
        myName1.sendKeys("Abhishek Chaudhary");

        driver.switchTo().defaultContent();

        WebElement singleIFrame = driver.findElement(By.xpath("//a[text()='Single Iframe ']"));
        singleIFrame.click();

        driver.switchTo().frame("singleframe");

        WebElement myName2 = driver.findElement(By.tagName("input"));
        myName2.sendKeys("Abhishek Chaudhary");
    }
}
