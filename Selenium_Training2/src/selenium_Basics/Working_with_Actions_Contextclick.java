package selenium_Basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Working_with_Actions_Contextclick {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		Actions action=new Actions(driver);
		WebElement right_Click=driver.findElement(By.
				xpath("//span[contains(text(),'click')]"));
		action.contextClick(right_Click).build().perform();
		
		action.moveToElement(driver.findElement(By
				.xpath("//span[contains(text(),'Edit')]"))).click().perform();
		
		driver.switchTo().alert().accept();
		
	}
}
