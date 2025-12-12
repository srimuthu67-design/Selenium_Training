package selenium_Basics;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class Wroking_with_Keyboard_Actions {
	public static void main(String[]args) throws Exception {
		WebDriver driver = new ChromeDriver();
		WebDriver driver1=new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		driver1.get("https://demowebshop.tricentis.com/");
		
		Actions action=new Actions(driver);
		WebElement search=driver.findElement(By.id("small-searchterms"));
//		action.moveToElement(search).click().sendKeys("Mobiles").build().perform();
		
		action.moveToElement(search).click().keyDown(Keys.SHIFT)
		.sendKeys("books").keyUp(Keys.SHIFT).perform();
		Thread.sleep(2000);
		
		driver.quit();
	}

}
