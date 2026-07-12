package day05_xpath_cssselector;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.InvalidElementStateException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class C01_XpathClassWork {
    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        //https://the-internet.herokuapp.com/add_remove_elements/ adresine gidin

        driver.get("https://the-internet.herokuapp.com/add_remove_elements/");
        driver.navigate().refresh();
        driver.navigate().refresh();

        //  Add element butnuna basın
        driver.findElement(By.xpath("//*[contains(text(),'Add Element')]"));
        Thread.sleep(3000);

        // delete butonunun görünür olduğunu test edin
        WebElement deleteButton = driver.findElement(By.xpath("//*[.='Delete']"));
        if(deleteButton.isDisplayed()){
            System.out.println("TEST PASSED");
        }else{
            System.out.println("TEST FAILED");
        }

        //Delete tuşuna basin
        Thread.sleep(3000);
        deleteButton.click();
        // Add/Remove Elements" yazısının görünür olduğunu test edin
        Thread.sleep(3000);
        WebElement addRemoveText = driver.findElement(By.xpath("//h3"));
        System.out.println(addRemoveText.isDisplayed() ? "TEST PASSED" : "TEST FAILED");
        // sayfayi kapatiniz
        driver.quit();








    }
}
