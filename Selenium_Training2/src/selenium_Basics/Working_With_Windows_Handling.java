package selenium_Basics;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Working_With_Windows_Handling {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		
		Thread.sleep(2000);
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("5g Mobiles");
		driver.findElement(By.xpath("//span[@id='nav-search-submit-text']")).click();
		
		//Identify Parent Window
		String parent=driver.getWindowHandle();
		System.out.println(parent);
		
		//Navigate to child window
		driver.findElement(By.partialLinkText("Samsung Galaxy M06 5G ")).click();
		
		//Identify all the window
		Set<String> all_window = driver.getWindowHandles();
		System.out.println(all_window);
		
		//Iterate on all window
		for(String window:all_window) {
			
			Thread.sleep(2000);
			driver.switchTo().window(window);
			String title=driver.getTitle();
			System.out.println(title);
			
			if(title.contains("Samsung Galaxy M06 5G")) {
				Thread.sleep(3000);
				driver.findElement(By.xpath("(//input[@id='add-to-cart-button'])[2]")).click();
				Thread.sleep(2000);
				driver.findElement(By.linkText("Go to Cart")).click();
				
			}
			Thread.sleep(2000);
		}
		driver.close();
//		driver.switchTo().window(parent);
//		driver.quit();
	}

}
