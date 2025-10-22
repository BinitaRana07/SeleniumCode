package seleniumPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Assign_79 {
	public static void main(String[] args)
	{
		FirefoxDriver driver= new FirefoxDriver();
		driver.get("https://www.google.com/");
		driver.findElement(By.id("L2AGLb")).click();
		WebElement search= driver.findElement(By.className("gLFyf"));
		search.sendKeys("India" + Keys.ENTER);
	}
}
