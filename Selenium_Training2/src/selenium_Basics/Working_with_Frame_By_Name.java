package selenium_Basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Working_with_Frame_By_Name {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///D:/Iframe.html");
		Thread.sleep(2000);
		
		driver.switchTo().frame("frame1");
		driver.findElement(By.linkText("Register")).click();
		Thread.sleep(2000);	
		
		driver.switchTo().parentFrame();
		driver.findElement(By.linkText("Google")).click();
		Thread.sleep(2000);
	}

}
