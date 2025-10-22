package seleniumPackage;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class iframe_HDFC {
	 public static void main(String[] args) throws InterruptedException {

         ChromeDriver driver=new ChromeDriver();
         driver.get("https://www.hdfcbank.com/");
         driver.manage().window().maximize();
         Thread.sleep(10000);
        WebElement e1= driver.findElement(By.xpath("//button[@ng-mouseover='mainctrl.login();']"));
         Actions a1=new Actions(driver);
         a1.moveToElement(e1).perform();
         WebElement e2= driver.findElement(By.linkText("NetBanking"));
         e2.click();
         
         Set<String> ids=  driver.getWindowHandles();
         Iterator<String> id= ids.iterator();//get parents child id
         String parentid=id.next();
         String childid= id.next();
         driver.switchTo().window(childid);//switch to child window
         
         Thread.sleep(3000);
         
         WebElement iframe= driver.findElement(By.name("login_page"));
         driver.switchTo().frame(iframe);
         WebElement customerID=  driver.findElement(By.name("fldLoginUserId"));
         customerID.sendKeys("45874512"); 
	 }

}
