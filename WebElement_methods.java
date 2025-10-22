package seleniumPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElement_methods {
	public static void main(String[] args) 
    {
            ChromeDriver driver=new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("file:///Users/vinnirana/Downloads/learningHTML1.html");
            WebElement e1=  driver.findElement(By.name("lname"));
            System.out.println(e1.isDisplayed());
            System.out.println(e1.isEnabled());
                    if(e1.isDisplayed() && e1.isEnabled() )
                    {
                            System.out.println("Perform action");
                    }
                    else
                    {
                            System.out.println("Cant perform on those componnets which are not present or enabled");
                    }
            
            
            }

}
