package seleniumPackage;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FlipkartAutosuggestion {
	public static void main(String[] args) throws InterruptedException
	{
		ChromeDriver driver= new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		WebElement search= driver.findElement(By.name("q"));
		search.sendKeys("Mobile");
		Thread.sleep(3000);
		List<WebElement> suggest=driver.findElements(By.xpath("//form[@action='/search']/ul/li"));
		int count=suggest.size();
		System.out.println(count);
		suggest.get(2).click();
	}

}
