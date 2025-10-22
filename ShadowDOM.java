package seleniumPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;
import java.awt.AWTException;

public class ShadowDOM {
	 public static void main(String[] args) throws AWTException, InterruptedException 
     {
             ChromeDriver driver=new ChromeDriver();
             driver.get("https://www.airindia.com/");
             driver.manage().window().maximize();
             Thread.sleep(3000);
             WebElement cooki= driver.findElement(By.xpath("(//button[text()='Accept All'])[1]"));
             cooki.click();
     //        WebElement oneway= driver.findElement(By.name("one"));//this will not work 
     //        oneway.click();
             String jspath="return document.querySelector('#ai-booking-widget > ai-tab-group > ai-tab:nth-child(1) > ai-search-flight > slot-fb > div.ai-search-flight-wrapper > div.ai-search-trip > div > div.ai-search-trip-type > ai-radio-group').shadowRoot.querySelector('#radio0')";        
             Thread.sleep(3000);

             JavascriptExecutor js= driver;
             WebElement e1= (WebElement) js.executeScript(jspath);//upcasting
             e1.click();
     }

}
