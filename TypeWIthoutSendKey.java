
//How to type on componnet without using sendkeys

package seleniumPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;

public class TypeWIthoutSendKey {
	 public static void main(String[] args) 
     {
             ChromeDriver driver = new ChromeDriver();
             driver.get("https://www.google.com/");
             driver.findElement(By.id("L2AGLb")).click();
             WebElement e2 = driver.findElement(By.name("q"));
             // e2.sendKeys("India");
             //e2.sendKeys(Keys.ENTER);
            // JavascriptExdcutor js=driver;
             JavascriptExecutor js= driver;//alternate of sendKey
             js.executeScript("arguments[0].value='India'", e2);
             
     }

}
