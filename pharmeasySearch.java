package seleniumPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class pharmeasySearch {
	public static void main(String[] args) throws InterruptedException
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://pharmeasy.in/");
		Thread.sleep(5000);
		
		WebElement search= driver.findElement(By.className("c-bXbWpx-icOztnM-css"));
		search.click();
		driver.findElement(By.id("topBarInput")).sendKeys("Dolo" + Keys.ENTER);
	}

}
