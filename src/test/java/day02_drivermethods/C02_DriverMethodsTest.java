package day02_drivermethods;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class C02_DriverMethodsTest {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        //Amazon sayfasına gidelim .https://amazon.com
        driver.get("https://amazon.com");

        //sayfanın basligini (Title) yazdirin
        String actualTitle = driver.getTitle();
        System.out.println("actualTitle = " + actualTitle);
        // sayfa başlığının "Amazon" içerdiğini test edin
        if (actualTitle.contains("Amazon")) {
            System.out.println("TEST PASSED");
        } else {
            System.out.println("TEST FAILED");
        }

        Thread.sleep(3000);


        // sayfa adresini (URL) YAZDİRİN

        String actualUrl = driver.getCurrentUrl();
        System.out.println("actualUrl =" + actualUrl);

        // SAYFA URL'İNİN "AMAZON" İÇERDİĞİNİ TEST EDİN
        if (actualTitle.contains("Amazon")) {
            System.out.println("TEST PASSED");
        } else {
            System.out.println("TEST FAILED");


            //SAYFA HANDLE DEĞERİNİ YAZDİRİN
            String amazonWindowHandle = driver.getWindowHandle();
            System.out.println("amazonWindowHandle = " + amazonWindowHandle);

            //SAYFA HTML KODLARİNDA "GATEWAY" KELİMESİ GEÇTİĞİNİ TEST EDİN

            String amazonHTML = driver.getPageSource();
            if (amazonHTML.contains("Gateway")) {
                System.out.println("TEST PASSED");
            } else {
                System.out.println("TEST FAILED");
                //SAYFAYI KAPATİN

                driver.close();

                //1 saat 15 . dakika


            }

        }

    }

}







