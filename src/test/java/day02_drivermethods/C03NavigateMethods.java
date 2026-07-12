package day02_drivermethods;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class C03NavigateMethods {
    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();


        //TechProEducation  anasayfasına gidelm./https://techproeducation.com
        driver.navigate().to("https://techproeducation.com");


        //amazon sayfasına gidelm /https://amazon.com
        Thread.sleep(3000);
        driver.navigate().to("https://amazon.com");


        //tekrar TechProEducation sayfasına dönelim
        Thread.sleep(3000);
        driver.navigate().back();// web sayfasına geri dönme işlemi yapar

        // yeniden amazon sayfasına gidelim
        Thread.sleep(3000);
        driver.navigate().forward();//web sayfasına ileri gitme işlemi yapar

        //sayfayı Refresh(yenile) yapalım
        Thread.sleep(3000);
        driver.navigate().refresh();//sayfayı yenileme işlemi yapar


        // sayfayı kapatakım / tüm sayfaları kapotalım


        Thread.sleep(3000);
        driver.quit();









    }
}
