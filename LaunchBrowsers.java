package seleniumPackage;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class LaunchBrowsers {
	public static void main(String[] args)
	{
		ChromeDriver cd=new ChromeDriver();
		cd.get("https://www.amazon.in");
		
		SafariDriver sd= new SafariDriver();
		sd.get("https://www.amazon.in");
		
		EdgeDriver ed=new EdgeDriver();
		ed.get("https://www.amazon.in");
		
		FirefoxDriver fd= new FirefoxDriver();
		fd.get("https://www.amazon.in");
	}
}
