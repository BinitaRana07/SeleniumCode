package seleniumPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ChatBot_iframe{
	public static void main(String[] args) throws InterruptedException
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://grotechminds.com/");
		Thread.sleep(3000);
		driver.findElement(By.id("chat-bot-launcher-button")).click();
		Thread.sleep(3000);
		
		WebElement iframe=driver.findElement(By.id("chat-bot-iframe"));
		driver.switchTo().frame(iframe);
		Thread.sleep(3000);
		driver.findElement(By.xpath("//textarea[@id='textInput']")).sendKeys("Vinni Rana"+Keys.ENTER);
	}

}
