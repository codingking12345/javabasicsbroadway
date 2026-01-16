package interactWithWebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class OrangeHrmDemoSite {
    WebDriver driver = new ChromeDriver();

    //method for loginPage
    public void loginPage(){
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }

    //method for login
    public void login(){
        //webElement for username
        WebElement userNameField = driver.findElement(By.cssSelector("input[name='username']"));
        userNameField.sendKeys("Admin");

        //webElement for password
        WebElement passwordField = driver.findElement(By.cssSelector("input[name='password']"));
        passwordField.sendKeys("admin123");

        //webElement for loginButton
        WebElement loginButton = driver.findElement(By.xpath("//button[text()=' Login ']"));
        loginButton.click();
    }

    //method for logout
    public void logOut(){
        //WebElement for logout dropdown
        WebElement logoutField = driver.findElement(By.xpath("//span[@class='oxd-userdropdown-tab']"));
        logoutField.click();

        //WebElement for logout button
        WebElement logout = driver.findElement(By.xpath("//a[text()='Logout']"));
        logout.click();
    }

    //method for jobTitle
    public void pim(){
        //WebElement for pim button
        WebElement pimClick = driver.findElement(By.xpath("//span[text()='PIM']"));
        pimClick.click();

        //WebElement for jobTitle
        WebElement jobTitle = driver.findElement(By.xpath("//label[text()='Job Title']/parent::div/following-sibling::div"));
        jobTitle.click();

        //WebElement for jobOption
        WebElement jobOption = driver.findElement(By.xpath("//span[text()='Automaton Tester']"));
        jobOption.click();
    }

    public static void main(String[] args){
        OrangeHrmDemoSite lg = new OrangeHrmDemoSite();

        //calling loginPage
        lg.loginPage();

        //calling login
        lg.login();

        //calling logout
        lg.logOut();

        //calling login
        lg.login();

        //calling pim
        lg.pim();
    }
}
