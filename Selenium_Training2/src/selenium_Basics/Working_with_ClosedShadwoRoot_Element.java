package selenium_Basics;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Working_with_ClosedShadwoRoot_Element {
	public static void main(String[] args) throws Exception {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/shadow/closed?sublist=1");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section/h1")).click();
		Actions action=new Actions(driver);
		action.sendKeys(Keys.TAB).perform();
		Thread.sleep(1000);
		action.sendKeys("Shree").perform();
		action.sendKeys(Keys.TAB).perform();
		Thread.sleep(1000);
		action.sendKeys("navirah").perform();
		
		driver.quit();
		
		
	}
}
