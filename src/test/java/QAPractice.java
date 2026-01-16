import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v140.css.model.CSSPositionTryRule;

import java.time.Duration;

public class QAPractice {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://demoqa.com/automation-practice-form");

        WebElement firstName = driver.findElement(By.id("firstName"));
        firstName.sendKeys("Abhishek");

        WebElement lastname = driver.findElement(By.id("lastName"));
        lastname.sendKeys("Chaudhary");

        WebElement emailAddress = driver.findElement(By.id("userEmail"));
        emailAddress.sendKeys("abhi123@gmail.com");

        WebElement male = driver.findElement(By.cssSelector("label[for='gender-radio-1']"));
        male.click();

        WebElement mobileNumber = driver.findElement(By.id("userNumber"));
        mobileNumber.sendKeys("9845102356");

//        WebElement dateOfBirth = driver.findElement(By.id("dateOfBirthInput"));
  //      dateOfBirth.click();

     //   WebElement subjects = driver.findElement(By.cssSelector("div.subjects-auto-complete__value-container"));
       // subjects.sendKeys("math");

        WebElement sports = driver.findElement(By.cssSelector("//label[@for='hobbies-checkbox-1' and @class='custom-control-label']"));
        sports.click();

        WebElement textArea = driver.findElement(By.id("currentAddress"));
        textArea.sendKeys("I love sports.");

        //WebElement states = driver.findElement(By.xpath("//div[@class=' css-2b097c-container' and @id='state']/descendant::div[1]"));
        //states.click();

        //WebElement city = driver.findElement(By.xpath("//div[@class=' css-2b097c-container' and @id='city']/descendant::div[2]"));
        //city.click();

        WebElement submit = driver.findElement(By.xpath("//button[text()='Submit']"));
        submit.click();
    }
}
