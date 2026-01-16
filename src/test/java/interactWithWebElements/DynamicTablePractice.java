package interactWithWebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class DynamicTablePractice {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://testautomationpractice.blogspot.com/");

        WebElement dynamicWebTable = driver.findElement(By.xpath("//h2[text()='Dynamic Web Table']"));

        JavascriptExecutor jse = (JavascriptExecutor) driver;
        jse.executeScript("arguments[0].scrollIntoView()",dynamicWebTable);

        List<WebElement> totalNumberOfRows = driver.findElements(By.xpath("//table[@id='taskTable']/tbody/tr"));
        totalNumberOfRows.size();

        for(int rows=1; rows<=totalNumberOfRows.size(); rows++){
                WebElement textOfTheFirstColumn = driver.findElement(By.xpath("//table[@id='taskTable']//tr["+rows+"]/td[1]"));

                if(textOfTheFirstColumn.getText().equals("Firefox")){
                    String percentSymbol = driver.findElement(By.xpath("//td[text()='Firefox']/following-sibling::td[contains(text(),'MB')]")).getText();
                    String cpuLoadValue = driver.findElement(By.xpath("//div[@id='displayValues']/p[2]")).getText();

                    if (cpuLoadValue.contains(percentSymbol)){
                        System.out.println("The value is same");
                    }else{
                        System.out.println("The value is not same");
                    }
                }
        }
    }
}
