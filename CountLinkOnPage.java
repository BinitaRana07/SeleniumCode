package seleniumPackage;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CountLinkOnPage {
	 public static void main(String[] args) throws InterruptedException 
     {
             ChromeDriver driver=new ChromeDriver();
     driver.get("https://www.google.com");
     driver.findElement(By.id("L2AGLb")).click();//accept cookies
     
     driver.manage().window().maximize();//maximize window
     List<WebElement> list= driver.findElements(By.tagName("a"));
     int count= list.size(); //all the links count
     System.out.println(count);
     
     for(int i=0; i<count;i++)
     {
     WebElement we= list.get(i); //get all the links 
     String s= we.getAttribute("href"); 
     String s1= we.getText();//get link text
     System.out.println(s);
     System.out.println(s1);
     }
    }

}
