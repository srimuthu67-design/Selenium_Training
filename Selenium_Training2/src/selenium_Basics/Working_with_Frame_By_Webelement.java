package selenium_Basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Working_with_Frame_By_Webelement {
	public static void main(String[] args) throws Exception {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///D:/Iframe.html");
		Thread.sleep(2000);
		
		//Switch by using WebElement-Frame id should be given
		driver.switchTo().frame(driver.findElement(By.id("FR1")));
		driver.findElement(By.id("small-searchterms")).sendKeys("mobiles");
	}
}
