package day02_drivermethods;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class C04_ManageMethods {
    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        //TechProEducation  anasayfasına gidelm./https://techproeducation.com
        driver.get("https://techproeducation.com");

        // sayfanın konumunu ve boyutlarını yazdirin
        System.out.println("sayfanın konumu = " + driver.manage().window().getPosition());
        System.out.println("sayfanin ölçüleri = " + driver.manage().window().getSize());


        // sayfayi simge durumuna getirin
        driver.manage().window().minimize();

        //simge durumunda 3 saniye bekleyip sayfayi maksimize yapın
        Thread.sleep(3000);
        driver.manage().window().maximize();

        //sayfanın konumunu ve boyutlarını maximize durumunda yazdirin
        System.out.println("sayfanın konumu = " + driver.manage().window().getPosition());
        System.out.println("sayfanin ölçüleri = " + driver.manage().window().getSize());

        // sayfayi fullscreen yapın
        driver.manage().window().fullscreen();
        Thread.sleep(3000);

        //sayfanın konumunu ve boyutlarını fullscreen durumunda yazdirin
        System.out.println("sayfanın konumu = " + driver.manage().window().getPosition());
        System.out.println("sayfanin ölçüleri = " + driver.manage().window().getSize());

        // sayfayi kapatin

        driver.close();











    }
}
