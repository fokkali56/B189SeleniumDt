package day05_xpath_cssselector;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class C03_ClassWork {
    public static void main(String[] args) throws InterruptedException {


        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));


        //http://zero.webappsecurity.com sayfasına gidin
        driver.get("http://zero.webappsecurity.com");

        //Signin bbuttonuna tıklayın
        driver.findElement(By.cssSelector("button[type='button']")).click();

        //Login alanına "username" yazdirin
        //Passwprd alanine "password" yazdirin

        //Sign in buttonuna tıklayin
        WebElement login = driver.findElement(By.cssSelector("input[type='text']"));
        login.sendKeys("username" , Keys.TAB,"password",Keys.ENTER);
        Thread.sleep(3000);
        driver.navigate().back();

        // Online  Banking altındaki  Pay Bills sayfasina gidin
        driver.findElement(By.cssSelector("li[id='onlineBankingMenu']")).click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//span[.='Pay Bills']")).click();

        // omount kısmna yatırmak istediğniz herhangi bir miktarı girin
        WebElement amount = driver.findElement(By.cssSelector("input[name='amount']"));
        amount.sendKeys("500",Keys.TAB,"2025-17-10",Keys.TAB,Keys.TAB);
        Thread.sleep(3000);
        amount.sendKeys(Keys.ENTER);

        //tarih kısmına "2025-17-07" yazdirin
        // Pay buttonuna tıklyin

        // "The payment was succesfuly submitted." mesajının çıktığını kontrol edin

        WebElement message = driver.findElement(By.xpath("(//span)[1]"));
        String actualSuccesMessage = message.getText();
        String expectedSuccesMessage="The payment was successfuly submitted.";
        if (actualSuccesMessage.equals(expectedSuccesMessage)){
            System.out.println("TEST PASSED");
        }else{
            System.out.println("TEST FAILED");
        }
        // sayfayı kapatınız
        driver.close();







    }
}
