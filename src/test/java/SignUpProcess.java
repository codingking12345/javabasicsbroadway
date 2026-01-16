import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class SignUpProcess {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://authorized-partner.vercel.app/");

        WebElement getStarted = driver.findElement(By.linkText("Get Started"));
        getStarted.click();

        driver.get("https://authorized-partner.vercel.app/register");

        WebElement tickMark = driver.findElement(By.id("remember"));
        tickMark.click();

        WebElement cont = driver.findElement(By.linkText("Continue"));
        cont.click();

        driver.get("https://authorized-partner.vercel.app/register?step=setup");

        WebElement firstName = driver.findElement(By.cssSelector("input[placeholder='Enter Your First Name']"));
        firstName.sendKeys("Abhishek");

        WebElement lastName = driver.findElement(By.cssSelector("input[placeholder='Enter Your Last Name']"));
        lastName.sendKeys("Chaudhary");

        WebElement emailAddress = driver.findElement(By.cssSelector("input[placeholder='Enter Your Email Address']"));
        emailAddress.sendKeys("abhichaudhary056@gmail.com");

        WebElement phoneNumber = driver.findElement(By.cssSelector("input[placeholder='00-00000000']"));
        phoneNumber.sendKeys("9840327478");

        WebElement password = driver.findElement(By.name("password"));
        password.sendKeys("Abcd1234@");

        WebElement confirmPassword = driver.findElement(By.name("confirmPassword"));
        confirmPassword.sendKeys("Abcd1234@");

        WebElement next = driver.findElement(By.xpath("//button[text()='Next']"));
        next.click();

    }
}
