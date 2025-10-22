package seleniumPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SearchMedicine {
	public static void main(String[] args) throws InterruptedException
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.1mg.com/");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//div[text()='Cancel']")).click();
		
		WebElement searchBox= driver.findElement(By.id("srchBarShwInfo"));
		
		searchBox.sendKeys("Paracetamol"+Keys.ENTER);
		
		/*Another way to search and click
		 * searchBox.sendKeys("Paracetamol");
		 * WebElement searchButton= driver.findElement(By.xpath("//div[@class='header_search_icon']\n"));
		searchButton.click();*/
	}

}
