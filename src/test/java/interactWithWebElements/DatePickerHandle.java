package interactWithWebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class DatePickerHandle {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://jqueryui.com/datepicker/");

        WebElement iframeElement = driver.findElement(By.xpath("//iframe[@class='demo-frame']"));
        driver.switchTo().frame(iframeElement);

        WebElement datePicker = driver.findElement(By.id("datepicker"));
//        datePicker.sendKeys("01/11/2026");
        datePicker.click();

        String year = "2028";
        String month = "December";
        String day = "31";

        while (true) {
            WebElement monthField = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']"));
            WebElement yearField = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']"));
            WebElement nextButton = driver.findElement(By.xpath("//span[text()='Next']"));

            String monthText = monthField.getText();
            String yearText = yearField.getText();

            if (monthText.equals(month) && yearText.equals(year)) {
                break;
            }else{
                nextButton.click();
            }
        }

        List<WebElement> calenderDate = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']/tbody/tr/td/a"));

        //for(option date:calenderDate){

        //}
    }
}