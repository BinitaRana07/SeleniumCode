package seleniumPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.Select;

public class RegistrationPage {
	public static void main(String[] args) throws InterruptedException
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://grotechminds.com/registration/");
		WebElement name=driver.findElement(By.id("fname"));
		name.sendKeys("Vinni");
		WebElement lastname=driver.findElement(By.id("lname"));
		lastname.sendKeys("Rana");
		WebElement email=driver.findElement(By.name("email"));
		email.sendKeys("binitarana7@gmail.com");
		WebElement pass=driver.findElement(By.cssSelector("input[name='password']"));
		pass.sendKeys("Rana@07");
	    
		WebElement gender=driver.findElement(By.id("Female"));
		gender.click();
	    
		
		WebElement skill=driver.findElement(By.xpath("//span[@title='Select a Skill']"));
	    skill.click();
	    Thread.sleep(2000);
	    driver.findElement(By.xpath("//li[@class='select2-results__option' and text()='Technical Skills']")).click();
		//Select s1= new Select(skill);
		//s1.selectByVisibleText("Technical Skills");
	    WebElement skilltype= driver.findElement(By.xpath("//span[@id='select2-technicalskills-container']"));
	    skilltype.click();
	    driver.findElement(By.xpath("//li[@class='select2-results__option' and text()='Advanced Java']")).click();
	    
	    WebElement SelectSubject=driver.findElement(By.xpath("//span[@id='select2-nontechnicalskills-container']"));
	    SelectSubject.click();
	  //  Thread.sleep(2000);
	    driver.findElement(By.xpath("//li[@class='select2-results__option' and text()='History']")).click();
	    
	    WebElement country=driver.findElement(By.xpath("//span[@id='select2-Country-container']"));
	    country.click();
	    WebElement searchBox = driver.findElement(By.xpath("//input[@class='select2-search__field']"));
        searchBox.sendKeys("India");
	   Thread.sleep(5000);
	    driver.findElement(By.xpath("//li[contains(@class,'select2-results__option') and text()='India']")).click(); 
	    
	    WebElement address1=driver.findElement(By.id("Present-Address"));
	    address1.sendKeys("London, United Kingdom");
	    
	    WebElement address2=driver.findElement(By.id("Permanent-Address"));
	    address2.sendKeys("Rishikesh, Uttarakhand(India)");
	    
	    WebElement pincode=driver.findElement(By.id("Pincode"));
	    pincode.sendKeys("249125");
	    
	   // Thread.sleep(3000);
	    WebElement religion=driver.findElement(By.xpath("//span[@id='select2-Relegion-container']"));
	    religion.click();
	    Thread.sleep(2000);
	   driver.findElement(By.xpath("//li[@class='select2-results__option' and text()='Hindu']")).click();
	  
	    WebElement upload=driver.findElement(By.id("file"));
	    upload.sendKeys("/Users/vinnirana/Desktop/image1.png");
	    
	    Thread.sleep(2000);
	    WebElement relocate=driver.findElement(By.id("relocate"));
	    relocate.click();
	    
	    Thread.sleep(3000);
	    driver.findElement(By.xpath("//button[@name='Submit']")).click();
	    
	    }

}
