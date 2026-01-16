import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BasicAutomation {
    public static void main(String[] args) {
//            WebDriver driver = new ChromeDriver();
//            driver.manage().window().maximize(); // maximize the window
//
//            driver.get("https://www.saucedemo.com/");
//
//            WebElement username = driver.findElement(By.id("user-name"));
//            username.sendKeys("standard_user");
//
//            WebElement password = driver.findElement(By.id("password"));
//            password.sendKeys("secret_sauce");
//
//            WebElement login = driver.findElement(By.id("login-button"));
//            login.click();
//       }
//}
//        WebDriver driver = new ChromeDriver();
//        driver.manage().window().maximize();
//
//        driver.get("https://www.saucedemo.com/");
//
//        WebElement us = driver.findElement(By.name("user-name"));
//        us.sendKeys("standard_user");
//
//        WebElement ps = driver.findElement(By.name("password"));
//        ps.sendKeys("secret_sauce");
//
//        WebElement login = driver.findElement(By.name("login-button"));
//        login.click();

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.saucedemo.com/");

        WebElement us = driver.findElement(By.className("input_error"));
        us.sendKeys("standard_user");

        WebElement ps = driver.findElement(By.id("password"));
        ps.sendKeys("secret_sauce");

        WebElement login = driver.findElement(By.className("submit-button"));
        login.click();


    }
}