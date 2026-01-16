package interactWithWebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class HandlingAlerts {
    WebDriver driver = new ChromeDriver();
    public void setup(){
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://practice-automation.com/popups/");
    }

    public void alertPopup(){
        setup();
        WebElement popUpButton = driver.findElement(By.xpath("//button[@id='alert']"));
        popUpButton.click();
        driver.switchTo().alert().accept();
    }

    public void confirmPopUp(){
        setup();
        WebElement confirmPopUpButton = driver.findElement(By.id("confirm"));
        confirmPopUpButton.click();
        driver.switchTo().alert().dismiss();
    }

    public void promptPopUp(){
        setup();
        WebElement promptPopUpButton = driver.findElement(By.id("prompt"));
        promptPopUpButton.click();
        driver.switchTo().alert().sendKeys("Broadway");
        driver.switchTo().alert().accept();
    }

    public static void main(String[] args) {
        HandlingAlerts hd = new HandlingAlerts();
        hd.alertPopup();
        hd.confirmPopUp();
        hd.promptPopUp();
    }
}

//for ok = .accept
//for cancel = .dismiss