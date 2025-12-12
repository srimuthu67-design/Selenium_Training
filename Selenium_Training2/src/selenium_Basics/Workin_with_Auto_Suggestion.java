package selenium_Basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;

public class Workin_with_Auto_Suggestion {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		//driver.get("https://demowebshop.tricentis.com/");
		//Straight Forward auto Suggestion
//		driver.findElement(By.id("small-searchterms")).sendKeys("comp");
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("(//a[text()='Build your own expensive computer'])[2]")).click();
		
		
		//Working with flipkart
		driver.get("https://www.flipkart.com/");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@title='Search for Products, Brands and More']")).sendKeys("shoes");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[text()='shoes']")).click();
		
		driver.quit();
		
	
	}

}
