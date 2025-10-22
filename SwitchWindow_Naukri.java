package seleniumPackage;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.safari.SafariDriver;

public class SwitchWindow_Naukri {
	public static void main(String[] args) throws InterruptedException
	{
		ChromeDriver driver=new ChromeDriver();
		//SafariDriver driver=new SafariDriver();
		driver.get("https://www.naukri.com/registration/createAccount?");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		WebElement register= driver.findElement(By.className("google-text"));
		register.click();
		Set<String> ids= driver.getWindowHandles();////to get parents and child ids
		System.out.println(ids);
		Iterator<String> id=ids.iterator();//to separate the parents and child id
		String parentId= id.next();//get parent id
		String childId= id.next();//get child id
		driver.switchTo().window(childId);
		Thread.sleep(3000);
		driver.close();
	}

}
