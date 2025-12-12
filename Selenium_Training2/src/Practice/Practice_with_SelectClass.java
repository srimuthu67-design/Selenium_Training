package Practice;

import java.awt.event.ActionEvent;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class Practice_with_SelectClass {
	public static void main(String[] args) throws Exception {
		
		//ChromeOptions option=new ChromeOptions();
		//option.addArguments("--disable-notifications");
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.myntra.com/");
		
		//option.addArguments("--disable-notifications");
		Actions action=new Actions(driver);
		WebElement men=driver.findElement(By.className("desktop-main"));
		action.moveToElement(men).build().perform();
		action.moveToElement(driver.findElement(By
				.xpath("(//a[text()='T-Shirts'])[1]"))).click().build().perform();
		
		WebElement sel=driver.findElement(By.xpath("//div/div[@class='sort-sortBy']"));
		action.moveToElement(sel).perform();
		driver.findElement(By.xpath("//label[text()='Better Discount']")).click();
		
		String parent=driver.getWindowHandle();
		
		action.moveToElement(driver.findElement(By
				.xpath("//img[contains(@title,'Men Polo Collar Cotton T-shirts')]"))).click().build().perform();
		
		Set<String> all_win = driver.getWindowHandles();
		for(String wind:all_win) {
			driver.switchTo().window(wind);
			System.out.println(wind);
			System.out.println(driver.getTitle());
			if(driver.getTitle().contains("Lux Cozi")) {
				driver.findElement(By.xpath("//p[text()='S']")).click();
				driver.findElement(By.xpath("//div[text()='ADD TO BAG']")).click();
			}
		}
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("600016");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		
		driver.findElement(By.xpath("//span[text()='Bag']")).click();
		driver.findElement(By.xpath("//button[text()='REMOVE']")).click();
		
		driver.findElement(By.xpath("(//button[text()='REMOVE'])[2]")).click();
		driver.close();
		driver.switchTo().window(parent);
		
		WebElement element=driver.findElement(By.xpath("//input[@type='checkbox' and @value='Tshirts']"));
		
		System.out.println(driver.getWindowHandle());
		System.out.println(parent);
		element.click();
		Thread.sleep(2000);
		if(element.isSelected()) {
			element.clear();
		}
		
		//driver.quit();
	}
	
}
