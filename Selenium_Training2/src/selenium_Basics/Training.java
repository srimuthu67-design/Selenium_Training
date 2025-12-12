package selenium_Basics;

import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Training {
	public static void main(String[] args) throws Exception {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		String Parent=driver.getWindowHandle();
	
		driver.findElement(By.linkText("YouTube")).click();
		
		Set<String> child = driver.getWindowHandles();
		
		for(String window:child) {
			
			System.out.println(window);
			driver.switchTo().window(window);
			if(driver.getTitle().contains("YouTube")) {
				Thread.sleep(1000);
				driver.findElement(By.xpath("//input[@name='search_query']")).sendKeys("Baby Shorts");
				driver.findElement(By.xpath("//button[@title='Search']")).click();
				driver.close();
			}
		}
		driver.switchTo().window(Parent);
		
		//driver.findElement(By.id("small-searchterms")).sendKeys("mobiles");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		driver.switchTo().alert().dismiss();
		//driver.quit();
	}

}
