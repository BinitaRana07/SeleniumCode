// How to perform action on disable components

package seleniumPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Disabled_Action {
	public static void main(String[] args) throws InterruptedException 
    {
            ChromeDriver driver=new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("file:///Users/vinnirana/Downloads/learningHTML1.html");
            Thread.sleep(3000);
            WebElement e1= driver.findElement(By.id("121"));
            //e1.sendKeys("Rana");
            JavascriptExecutor js= driver;
            js.executeScript("arguments[0].removeAttribute('disabled')", e1);
            Thread.sleep(3000);
            e1.sendKeys("Rana");
            
            }

}
