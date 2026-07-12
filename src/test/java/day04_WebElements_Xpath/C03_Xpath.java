package day04_WebElements_Xpath;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class C03_Xpath {
    public static void main(String[] args) {

/*
       SYNTAX

        //tagname [@attributeName = 'attributeDegeri'] [ index]

 */

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));


        //web sayfasına gidin
        driver.get("https://www.amazon.com/");
        driver.navigate().refresh();
        driver.navigate().refresh();

        //arama kutusunda "city bike" aratın (arama kutusunu xpath şle locate edin
        WebElement aramaKutusu = driver.findElement(By.xpath("//input[@type = 'text' ]"));
        aramaKutusu.sendKeys("city bike ", Keys.ENTER);

        // amazonda görüntülenen ilgili sonuçların sayisini yazdirin
        WebElement aramaSonucu =driver.findElement(By.xpath("//div[@class='sg-col-inner'])[1]"));
        System.out.println(aramaSonucu.getText());//1-16 of over 7,000 results for "city bike"


        //sadece sonuç sayisini yazdiriniz
        String [] sonucsayisi = aramaSonucu.getText().split("");
        System.out.println("sonucsayisi = " + sonucsayisi [2]);

        // sonra karsınıza çıkan ilk sonucun metnine tıklayın
        driver.findElement(By.xpath("(//h2)[1]/a")) .click();
        // xpath alirken direkt taglari kullanarak unique  sonuç vermezse yukarida yaptiğimiz gibi index ile locate edebiliriz
        // önemli olan unique elde etmekir
        //sayfayi kapatiniz







    }
}
