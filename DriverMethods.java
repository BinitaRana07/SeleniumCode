package seleniumPackage;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverMethods {
    public static void main(String[] args) throws InterruptedException {
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://www.google.com");
        driver.findElement(By.id("L2AGLb")).click();

        String titleofpage = driver.getTitle();
        System.out.println(titleofpage);

        String parentid = driver.getWindowHandle();
        System.out.println(parentid);

        Set<String> parentidchilid = driver.getWindowHandles();
        System.out.println(parentidchilid);

        String url = driver.getCurrentUrl();
        System.out.println(url);

        Thread.sleep(3000);  // Wait 3 seconds

       // driver.close();// will close current tab or selected tab
      //  driver.quit();  // will close parent tab with all child tabs
        }
}




