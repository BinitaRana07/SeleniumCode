package seleniumPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Google_9Dots {
	public static void main(String[] args) throws InterruptedException
	{
	ChromeDriver driver= new ChromeDriver();//ChromeDriver is class
	
	driver.get("https://www.google.com");// get is method
	Thread.sleep(2000);
	driver.findElement(By.id("L2AGLb")).click();
	
	driver.findElement(By.xpath("//div[@class='gb_D']")).click();
	WebElement iframe1=driver.findElement(By.xpath("//iframe[@name='app']"));
	driver.switchTo().frame(iframe1);
	
	driver.findElement(By.linkText("YouTube")).click();
	
	}

}
