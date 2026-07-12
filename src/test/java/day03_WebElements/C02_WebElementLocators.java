package day03_WebElements;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.sql.SQLOutput;
import java.time.Duration;
import java.util.List;

public class C02_WebElementLocators {
    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));


        //google sayfasına gidelim
        driver.get("https://google.com");
        //arama kutusuna "name" attribute e göre bularak "selenıum" yzalım
        WebElement searchBox = driver.findElement(By.name("q"));
        searchBox.sendKeys("selenıum");

        // aramayı yapalm
        searchBox.submit();

        Thread.sleep(3000);

        //Başlığın selenıum içerdiğini test edelim
        String actualTitle = driver.getTitle();
        if (actualTitle.contains("selenıum")){
            System.out.println("TEST PASSED");
        }else{
            System.out.println("TEST FAILED");
        }

        //sayafada kaç tane link olduğunu yazdiralim
        List<WebElement>Links = driver.findElements(By.tagName("a"));
        System.out.println("Linklerin sayisi = " + Links.size());

        //sayfadaki linklerin metinleri varsa konsola YAZDİRALİM
        for (WebElement w : Links) {
            if (!w.getText().isEmpty())
            System.out.println(w.getText());
        }
        //sayfayı kapatalım





    }
}
