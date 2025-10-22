package seleniumPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class ChromedriverClass {
	
	        public static void main(String[] args) throws InterruptedException 
	        {
	                ChromeDriver driver=new ChromeDriver();
	                driver.get("https://www.amazon.in");
	                WebElement searchTextBox= driver.findElement(By.id("twotabsearchtextbox"));//webElement is interface and By is class has 8 static methods 
	                searchTextBox.sendKeys("Shoe");
	              //  searchTextBox.sendKeys(Keys.ENTER); //
	                
	                WebElement searchButton= driver.findElement(By.id("nav-search-submit-button"));
	               searchButton.click();

	        }
	

}
