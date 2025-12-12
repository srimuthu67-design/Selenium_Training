package selenium_Basics;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Working_with_Shadowroot_Element {
	public static void main(String[] args) throws Exception {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/");
		
		Thread.sleep(2000);
		driver.findElement(By.partialLinkText("UI Testing")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//section[contains(text(),'Shadow')]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='Shadow Root']")).click();
		Thread.sleep(1000);
		SearchContext shadow_name=driver.findElement(By.xpath("//form/div[1]")).getShadowRoot();
		shadow_name.findElement(By.cssSelector("input[type='text']")).sendKeys("Shree");
		
		SearchContext shadow_pass = driver.findElement(By.xpath("//form/div[2]")).getShadowRoot();
		shadow_pass.findElement(By.cssSelector("input[type='text']")).sendKeys("navirah");
		
		Thread.sleep(1000);
		driver.quit();
	}

}
