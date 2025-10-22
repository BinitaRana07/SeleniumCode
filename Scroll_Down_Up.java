package seleniumPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;

public class Scroll_Down_Up {
    public static void main(String[] args) throws InterruptedException 
    {
            ChromeDriver driver=new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.amazon.in/");
            Thread.sleep(2000);
            driver.navigate().refresh();
            Thread.sleep(2000);
            
            
            WebElement AWS= driver.findElement(By.xpath("//h5[text()='Amazon Web Services']"));
            Point p1= AWS.getLocation();
            int x= p1.getX();
            int y= p1.getY();
            JavascriptExecutor js= driver;
            js.executeScript("window.scrollBy(0,"+y+")");
            Thread.sleep(3000);
            js.executeScript("window.scrollBy(0,-500)");

            }

}
