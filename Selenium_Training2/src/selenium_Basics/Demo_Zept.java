package selenium_Basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Demo_Zept {
	public static void main(String[] args) throws Exception {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.zeptonow.com/");
		
		Actions action=new Actions(driver);
		
		WebElement search=driver.findElement(By.xpath("//span[contains(@class,'flex flex-1')]"));
		action.moveToElement(search).click().build().perform();
		
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Fruits");
		//driver.findElement(By.xpath("//input[@type='text']")).submit();
		action.moveToElement(search).keyDown(Keys.ENTER).keyUp(Keys.ENTER).perform();
		
		driver.findElement(By.partialLinkText("Grapes Bangalore")).click();
		driver.findElement(By.xpath("(//button[contains(text(),'Add To')])[2]")).click();
		driver.findElement(By.xpath("(//*[local-name()='svg'])[4]")).click();
		driver.findElement(By.xpath("//h6")).click();
		driver.findElement(By.xpath("//form/div/div/input")).sendKeys("8746532697");
		driver.findElement(By.xpath("//button[contains(@class,'absolute top')]")).click();
		Thread.sleep(2000);
		
		driver.quit();
	}

}
