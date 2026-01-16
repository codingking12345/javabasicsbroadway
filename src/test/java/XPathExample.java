import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class XPathExample {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://www.saucedemo.com/");

        //xpath using tagName and attribute
        WebElement username = driver.findElement(By.xpath("//input[@data-test='username']"));
        WebElement password = driver.findElement(By.xpath("//input[@placeholder='Password']"));
        WebElement login = driver.findElement(By.xpath("//input[@data-test='login-button']"));

        username.sendKeys("standard_user");
        password.sendKeys("secret_sauce");
        login.click();
    }
}
//Xpath using and or for two or more attribute

//Xpath using contains
//tagName[contains(@attribute,"value")]

//Xpath using startsWith
//tagName[starts-with(@name,"value)]

//Xpath using button
//button[text()='value']

//Can be combined relative and absolute xpath according to the need