import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class CSSSelectorExample {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://www.saucedemo.com/");

//        tagname and id
//        WebElement username = driver.findElement(By.cssSelector("input#user-name"));
//        WebElement password = driver.findElement(By.cssSelector("input#password"));
//        WebElement loginButton = driver.findElement(By.cssSelector("input#login-button"));

//        tagname and classname
//        WebElement username = driver.findElement(By.cssSelector("input.input_error.form_input"));
//        WebElement password = driver.findElement(By.id("password"));
//        WebElement loginButton = driver.findElement(By.cssSelector("input.submit-button.btn_action"));

//        tagname and attribute
//        WebElement username = driver.findElement(By.cssSelector("input[placeholder='Username']"));
//        WebElement password = driver.findElement(By.cssSelector("input[placeholder='Password']"));
//        WebElement loginButton = driver.findElement(By.cssSelector("input[id='login-button']"));

        WebElement username = driver.findElement(By.cssSelector("input.input_error.form_input[placeholder='Username']"));
        WebElement password = driver.findElement(By.cssSelector("input.input_error.form_input[placeholder='Password']"));
        WebElement loginButton = driver.findElement(By.cssSelector("input.submit-button.btn_action[id='login-button']"));

        username.sendKeys("standard_user");
        password.sendKeys("secret_sauce");
        loginButton.click();
    }
}
