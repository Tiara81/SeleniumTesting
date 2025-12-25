package automationFramework;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class FirstTestCase {
    public static void main(String[] args) throws InterruptedException {
        System.setProperty("webdriver.edge.driver","C:\\Program Files\\edgedriver_win64\\msedgedriver.exe");
        WebDriver driver = new EdgeDriver();
        //membuka website Tokopedia
        driver.get("https://www.tokopedia.com/");
        
        //maximize windows tokopedia
        driver.manage().window().maximize();
        //klik daftar
        driver.findElement(By.xpath("//*[@id=\"header-main-wrapper\"]/div[2]/div[5]/button[2]")).click();
        //navigasi kembali ke halaman sebelumnya
        driver.navigate().back();
        //input search baju
        driver.findElement(By.xpath("//*[@id=\"header-main-wrapper\"]/div[2]/div[2]/div/div/div/div/input")).sendKeys("baju" + Keys.ENTER);
        Thread.sleep(3000);
        //klik shop
        driver.findElement(By.xpath("//*[@id=\"zeus-root\"]/div/div[2]/div/div[2]/div[1]/div/button[2]")).click();
        Thread.sleep(5000);
        WebElement checkbox = driver.findElement(By.xpath("//*[@id=\"zeus-root\"]/div/div[2]/div/div[1]/div[1]/div/div/div/div[2]/div/div/div/div[1]/div/div/span"));
        checkbox.click();
        Thread.sleep(5000);
        //klik tombol masuk
        driver.findElement(By.xpath("//*[@id=\"header-main-wrapper\"]/div[2]/div[5]/button[1]")).click();
        //klik tombol QR
        driver.findElement(By.xpath("/html/body/div[7]/div[2]/article/div/button[1]")).click();
        driver.findElement(By.xpath("//*[@id=\"email-phone\"]")).sendKeys("email@email.com" + Keys.ENTER);
        
    }
}
