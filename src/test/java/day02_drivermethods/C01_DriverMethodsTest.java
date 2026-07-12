package day02_drivermethods;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class C01_DriverMethodsTest {

    public static void main(String[] args) {

        WebDriverManager .chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        // Amazon sayfasına gidelm
        String amazonUrl = "https://amazon.com";
        String techProUrl = "https://techproeducation.com";
        driver.get(amazonUrl);

        // Sayfa Başlığını konsola yazdıralım
        String actualTitle = driver.getTitle();
        System.out.println("Amazon Sayfasının başlık bilgisi = "+actualTitle);



        // sayfanın URL'ini konsola yazdiralim

        String actualUrl = driver.getCurrentUrl();//methodu girilen sayfanın Url 'ini verir
        System.out.println("Amazon sayfası Url i = "+actualUrl);

        // Techproeducation sayfasına gidelim
        driver.get(techProUrl);


        // sayfa başlığını konsola yazdiralim
        String techProEducationTitle = driver.getTitle();
        System.out.println("techPro sayfasının başlık bilgisi ="+techProEducationTitle);


        // sayfanin URL'ini konsola yazdiralim

        String techProEducationUrl = driver.getCurrentUrl();
        System.out.println("techPro sayfasının Url i  = "+ techProEducationUrl);











    }
}
