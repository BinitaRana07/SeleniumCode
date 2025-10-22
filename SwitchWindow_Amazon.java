package seleniumPackage;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchWindow_Amazon {
	public static void main(String[] args) throws InterruptedException
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.co.uk/");
		driver.manage().window().maximize();
		WebElement signin= driver.findElement(By.xpath("//span[text()='Hello, sign in']"));
		signin.click();
		
		//Login to amazon
		Thread.sleep(3000);
		WebElement email=driver.findElement(By.id("ap_email"));
		email.sendKeys("7587358959");
		driver.findElement(By.id("continue")).click();
		Thread.sleep(2000);
		WebElement password=driver.findElement(By.name("password"));
		password.sendKeys("London@789");
		driver.findElement(By.id("signInSubmit")).click();
		
		//Search a product
		Thread.sleep(3000);
		WebElement search=driver.findElement(By.id("twotabsearchtextbox"));
		search.sendKeys("perfume"+Keys.ENTER);
		Thread.sleep(2000);
		List<WebElement> w=driver.findElements(By.xpath("//img[@class=\"s-image\"]"));
		w.get(0).click();
		
		//Add to wishlist and then cart
		WebElement wish=driver.findElement(By.id("add-to-wishlist-button"));
		wish.click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//span[@id='atwl-list-name-195ZOQ2HC1ZVY']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[text()='View your List']")).click();
		driver.findElement(By.xpath("//span[@id='pab-ILXC5HG1DEOGH']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//span[text()='View Shopping Basket']")).click();
		
		//checkout
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@value='Proceed to checkout']")).click();
		driver.findElement(By.xpath("//input[@class='a-button-input']")).click();
		
		Thread.sleep(3000);
		WebElement addCard= driver.findElement(By.xpath("//a[@class='a-link-emphasis pmts-add-cc-default-trigger-link']"));
		addCard.click();
		
		//switch to the iframe
		Thread.sleep(3000);
		WebElement iframe= driver.findElement(By.cssSelector("iframe[name^='ApxSecureIframe']"));//locate the iframe
		driver.switchTo().frame(iframe);//switch to iframe
		
		//add card details
		driver.findElement(By.xpath("//input[@placeholder='Card number']")).sendKeys("4111 1111 1111 1111");
		driver.findElement(By.xpath("//input[@placeholder='Expiry']")).sendKeys("12/30");
		driver.findElement(By.xpath("//input[@placeholder=\"Security Code\"]")).sendKeys("123");
		driver.findElement(By.xpath("//input[@placeholder='Name on card']")).sendKeys("Vinni Rana");
		//driver.findElement(By.xpath("//div[text()='Add and continue']")).click();
		
		

	}

}
