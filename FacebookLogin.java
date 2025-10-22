package seleniumPackage;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookLogin {
	public static void main(String[] args) throws InterruptedException
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.xpath("(//div[@role='button' and contains(@aria-label,'Decline optional cookies')])[1]")).click();

		
		WebElement username= driver.findElement(By.id("email"));//findElement() → returns a WebElement object.
		username.sendKeys("binitarana7@gmail.com");
		
		WebElement password=driver.findElement(By.id("pass"));
		password.sendKeys("India@COuntry");
		
		Thread.sleep(3000);
		
		//driver.findElement(By.name("login")).click();
	   // driver.findElement(By.xpath("//button")).click();//assign 84
		driver.findElement(By.xpath("//button[text()='Log in']")).click();//Assign 84


	}

}
