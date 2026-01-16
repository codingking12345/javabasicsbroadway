package interactWithWebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class DynamicTable {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://practice.expandtesting.com/dynamic-table");

        List<WebElement> totalNumberOfRows = driver.findElements(By.xpath("//table[@class='table table-striped']"));
        System.out.println(totalNumberOfRows.size());

//        for (int rows=1; rows<=totalNumberOfRows; rows++){
//            WebElement firstColumnCheck = driver.findElement(By.xpath(""));
//
//
//
//        }
    }
}
