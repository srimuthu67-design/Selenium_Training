package selenium_Basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Demo_xpath {

	public static void main(String[] args) throws Exception {
		WebDriver driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		
		//Absolute xpath
//		driver.findElement(By.xpath("/html/body/input[1]")).sendKeys("Shree");
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("/html/body/input[2]")).sendKeys("shrees");
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("/html/body/input[3]")).click();
		Thread.sleep(2000);
		
		//Relative xpath
		//driver.findElement(By.xpath("//a[@class='ico-register']")).click();
		
		driver.findElement(By.xpath
				("(//*[local-name()='svg'])[1]")).click();
		

		
		//driver.quit();
		
		

	}

}
