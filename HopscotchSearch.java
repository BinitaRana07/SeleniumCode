package seleniumPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HopscotchSearch {
	public static void main(String[] args) throws InterruptedException
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.hopscotch.in/");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//a[@class='search search-icon']")).click();
	
		Thread.sleep(3000);
		WebElement search = driver.findElement(By.xpath("(//input[@placeholder='Search for products'])[3]"));
		Thread.sleep(3000);
		search.sendKeys("socks");
		search.sendKeys(Keys.ENTER);
		
	}

}
