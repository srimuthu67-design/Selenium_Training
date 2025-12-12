package selenium_Basics;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Working_with_Multiple_Windows {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		String parent=driver.getWindowHandle();

		driver.findElement(By.linkText("Facebook")).click();
		Thread.sleep(1000);
		Set<String> child = driver.getWindowHandles();
		
		for(String window:child) {
			
			driver.switchTo().window(window);
			if(driver.getTitle().contains("Facebook")) {
				Thread.sleep(2000);
				driver.findElement(By.xpath("(//input[@name='email'])[2]")).sendKeys("123@gmail.com");
				Thread.sleep(2000);
				driver.close();
			}
		}
		driver.switchTo().window(parent);
		Thread.sleep(2000);
		driver.findElement(By.id("small-searchterms")).sendKeys("mobiles");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		Thread.sleep(2000);
		
		driver.quit();
	}

}
