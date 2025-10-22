package seleniumPackage;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonAutosuggetion {
	public static void main(String[] args) throws InterruptedException
	{
		ChromeDriver driver= new ChromeDriver();
		driver.get("https://www.amazon.in");
		driver.manage().window().maximize();
		WebElement search=driver.findElement(By.cssSelector("input[id^='t']"));//using css selector
		
	//	WebElement search=driver.findElement(By.id("twotabsearchtextbox"));//using Xpath
		search.sendKeys("wireless mouse");
		Thread.sleep(3000);
		List<WebElement> suggetionList = driver.findElements(By.xpath("//div[@class='two-pane-results-container']/div/div"));
		int count=suggetionList.size();
		System.out.println(count);
		suggetionList.get(1).click();
	}

}
