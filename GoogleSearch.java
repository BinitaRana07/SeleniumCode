package seleniumPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
//import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleSearch {
	public static void main(String[] args) throws InterruptedException
	{
		ChromeDriver driver= new ChromeDriver();//ChromeDriver is class
		driver.get("https://www.google.com");// get is method
		Thread.sleep(3000);
		driver.findElement(By.id("L2AGLb")).click();
	//	driver.findElement(By.cssSelector("#APjFqb")).sendKeys("India");
		//driver.findElement(By.cssSelector(".gLFyf")).sendKeys("India");
		//driver.findElement(By.cssSelector("textarea.gLFyf")).sendKeys("India");
		//driver.findElement(By.cssSelector("textarea[name='q']")).sendKeys("India");
	//	driver.findElement(By.cssSelector("textarea.gLFyf[name='q']")).sendKeys("India");
		driver.findElement(By.cssSelector("textarea.gLFyf[name='q']")).sendKeys("India");
		
		//WebElement search=driver.findElement(By.id("APjFqb")); //WebElement is interface
	   //  search.sendKeys("India" + Keys.ENTER);
		
	//	driver.findElement(By.name("q")).sendKeys("India" + Keys.ENTER); // Search by name Assign 77
		
		//driver.findElement(By.tagName("textarea")).sendKeys("India" + Keys.ENTER); //Search by tagname Assign 78
		
		
		
		
	}

}
