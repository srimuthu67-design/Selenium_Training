package selenium_Basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Working_with_Synchronisation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");

		//WebDriverWait is nothing but the explicit wait
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.id("small-searchterms"))));
		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.linkText("Search"))));
		driver.findElement(By.id("small-searchterms")).sendKeys("Mobiles");
		driver.findElement(By.linkText("Search")).click();
		
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//div/h1"))));
		
		driver.quit();
		
		
		
	}

}
