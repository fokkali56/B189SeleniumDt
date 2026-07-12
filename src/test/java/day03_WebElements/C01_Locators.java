package day03_WebElements;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class C01_Locators {
    public static void main(String[] args) {


        WebDriverManager.chromedriver().setup();
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));


        // Amazon sayfasına gidiniz

        driver.get("https://amazon.com");

        // arama kutusunu locate ediniz ve iphone yazdirip aratiniz
     /*   WebElement aramaKutusu = driver.findElement(By.id("twotabsearchtextbox"));
        aramaKutusu.sendKeys("iphpne");
        aramaKutusu.submit();
        */

        // 2.yol
        driver.findElement(By.id("twotabsearchtextbox")).sendKeys("iphone" , Keys.ENTER);


        // sayafayı kapatiniz

        driver.close();


    }
}
