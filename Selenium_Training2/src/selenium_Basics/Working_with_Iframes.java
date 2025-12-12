package selenium_Basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Working_with_Iframes {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///D:/Iframe.html");
		Thread.sleep(2000);
		
		//Switch to frame1
		driver.switchTo().frame(0);
		
		driver.findElement(By.id("small-searchterms")).sendKeys("Computers");
		driver.findElement(By.linkText("Search")).click();
		
		//Switching to main page
		driver.switchTo().defaultContent();
		driver.findElement(By.linkText("Google")).click();
		
	}

}
