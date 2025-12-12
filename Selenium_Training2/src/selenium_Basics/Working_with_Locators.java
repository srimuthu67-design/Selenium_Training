package selenium_Basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Working_with_Locators {
	public static void main(String[] args) throws Exception {
		WebDriver driver=new ChromeDriver();
		driver.get("file:///D:/sample.html");
		driver.manage().window().maximize();
		//Enter the text in search text field
		//WebElement searchfield=driver.findElement(By.name("q"));
		//searchfield.sendKeys("mobile");
		
		//ID Locator
		//driver.findElement(By.id("small-searchterms")).sendKeys("mobiles");
		
		//linkText locator
//		driver.findElement(By.linkText("Register")).click();
//		Thread.sleep(2000);
//		driver.findElement(By.linkText("Log in")).click();
//		Thread.sleep(2000);
		
		//partialLinkText
//		driver.findElement(By.partialLinkText("Shopping")).click();
//		Thread.sleep(2000);
		
		//Tag name locator
		//driver.findElement(By.id("newsletter-email")).sendKeys("123@gmail.com");
		
		//className locator
		//driver.findElement(By.className("search-box-text")).sendKeys("Books");
		
		//CSS Locator
		//driver.findElement(By.cssSelector("input[id='small-searchterms']")).sendKeys("Mobiles");
		//driver.findElement(By.cssSelector("input[type='submit']")).click();
		
		//driver.findElement(By.cssSelector(".search-box-text.ui-autocomplete-input")).sendKeys("Computer");
		//driver.findElement(By.cssSelector(".button-1.search-box-button")).click();
		
		//Relative xpath
//		driver.findElement(By.xpath("//input[@id='pollanswers-1']")).click();
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("//input[@id='vote-poll-1']")).click();
//		Thread.sleep(2000);
		
		//Relative xpath using text attribute-> which means what we sees on webpage.
		//driver.findElement(By.xpath("//a[text()='Log in']")).click();
		
		//Relative xpath using contains method
		//driver.findElement(By.xpath("//a[contains(text(),'Books')][1]")).click();
		
		//Relative xpath using starts-with method
		//driver.findElement(By.xpath("(//a[starts-with(text(),'Digital downloads')])[1]")).click();
		
//		driver.findElement(By.xpath("//a[text()='camera']")).click();
//		Thread.sleep(2000);
		
		//xpath using ancestor and descendant
		//driver.findElement(By.xpath("(//input)[1]/../../div[1]/input[1]")).sendKeys("Shree");
		
		//xpath with preceding sibling
		driver.findElement(By.xpath("(//input)[2]/preceding-sibling::input")).sendKeys("Shree");
		//xpath using following-sibling
		driver.findElement(By.xpath("(//input)[1]/following-sibling::input")).sendKeys("Suresh");
		//driver.quit();
		
		//xpath using parent
		driver.findElement(By.xpath("(//input)[4]/parent::div/input[1]")).sendKeys("Qspiders");
	}

}
