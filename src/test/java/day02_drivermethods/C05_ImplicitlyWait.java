package day02_drivermethods;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class C05_ImplicitlyWait {
    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        // MAX 15 SANİYE SAYFADAKİ WEB ELEMENTLERİN OLUŞMASI İÇİN BEKLER
        /*
        BİR sayfaya gittiğmizde internetten kaynaklı işlem yapılmak istenen web elementler hemen oluşmayabilir
         dolayisiyla işlem yapılmak istenen  webelement henüz oluşmamış ise kodlarımız bu elemntleri bulamaz ve
         hata alırız  bu nedenle implicitly wait kullanark işimizin çoğunu hallederiz , bazi ekstra beklemeler
          için explicit wait konusunu öğrneceğiz
     */

        //TechProEducation  anasayfasına gidelm./https://techproeducation.com
        driver.get("https://techproeducation.com");

        //sayfanın başlığıın TechProEducation olduğunu tst ediniz
        String expectedTitle = "techpro Education";
        String actualTitle = driver.getTitle();
        System.out.println(actualTitle.equals(expectedTitle) ? "TEST PASSED" : "TEST FAİLED");


        // facebook sayfasına gidiniz
        driver.get("https://facebook.com");

        //sayfa url'inin facebook içerdiğini test ediniz
        if(driver.getCurrentUrl().contains("facebook")){
            System.out.println("TEST PASSED");
        }else {
            System.out.println("TEST FAİLED");
        }

        //techpro sayfasına geri dönünüz
        driver.navigate().back();

        // geri döndüğünüzü test ediniz
        actualTitle = driver.getTitle();
        if (actualTitle.equals(expectedTitle)){
            System.out.println("TEST PASSED");
        }else{
            System.out.println("TEST FAİLED");
        }

        // sayfayı kapatınz
        driver.close();











    }
}
