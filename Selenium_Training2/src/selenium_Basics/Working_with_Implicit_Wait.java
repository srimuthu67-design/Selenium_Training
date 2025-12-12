package selenium_Basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

public class Working_with_Implicit_Wait {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		//implicit wait--> It will hold the findElement and findElements method. 
		//So it will be applied to all the lines before searching for the element.
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.findElement(By.id("small-searchterms")).sendKeys("Books");
		driver.findElement(By.linkText("Search")).click();
		
		
		driver.quit();
	}

}
