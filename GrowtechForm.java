package seleniumPackage;

import org.openqa.selenium.chrome.ChromeDriver;

public class GrowtechForm {
	public static void main(String[] args) throws InterruptedException
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("file:///Users/vinnirana/Downloads/learningHTML1.html");
		Thread.sleep(3000);
	}

}
