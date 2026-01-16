package interactWithWebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class CheckBoxExample {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://testautomationpractice.blogspot.com/");

        List<WebElement> weekDaysCheckBoxes = driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
        for(WebElement weekDayCheckBox: weekDaysCheckBoxes){
            weekDayCheckBox.click();
        }
    }
}
