package seleniumPackage;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchWindow_Flipkart {
	public static void main(String[] args) throws InterruptedException
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		WebElement search= driver.findElement(By.className("Pke_EE"));
		search.sendKeys("Shoes" + Keys.ENTER);
		
		Thread.sleep(3000);
		List<WebElement> searchlist=driver.findElements(By.xpath("//a[@class='rPDeLR']"));
		searchlist.get(0).click();
		
		Set<String> ids=driver.getWindowHandles();//to get id
		
		Iterator<String> id=ids.iterator();
		String parentId=id.next();
		String childID=id.next();
		driver.switchTo().window(childID);
		Thread.sleep(3000);
		driver.close();
		
		}

}
