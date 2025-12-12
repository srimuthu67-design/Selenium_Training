package selenium_Basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Working_With_Actions_Class {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		//Actions Class object creation
		Actions action=new Actions(driver);
		WebElement element=driver.findElement(By
				.xpath("(//a[contains(text(),'Computers')])[1]"));
		Thread.sleep(2000);
		action.moveToElement(element).build().perform();
		WebElement desktop = driver.findElement(By.xpath("(//a[contains(text(),'Desktop')])[1]"));
		Thread.sleep(2000);
		action.moveToElement(desktop).click().perform();
	}

}
