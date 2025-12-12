package selenium_Basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class Working_with_Relative_Locators {

	public static void main(String[] args) throws Exception {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		//driver.findElement(RelativeLocator.with(By.tagName("input"))
			//	.toLeftOf(By.xpath("//input[@type='submit']"))).sendKeys("Mobiles");
		//driver.findElement(RelativeLocator.with(By.tagName("a"))
				//.toRightOf(By.linkText("Register"))).click();
		//driver.findElement(RelativeLocator.with(By.tagName("input")).above(By.id("pollanswers-2"))).click();

//		driver.findElement(By.id("small-searchterms")).sendKeys("Books");
//		driver.findElement(By.id("small-searchterms")).submit();
		
		//Getters 
		//getText()
//		driver.findElement(By.partialLinkText("Jewel")).click();
//		String name=driver.findElement(By.xpath("//h1[1]")).getText();
//		System.out.println(name);
		
		//getAttribute()
		
//		String vote=driver.findElement(By.id("vote-poll-1")).getAttribute("type");
//		System.out.println(vote);
//		
//		String search=driver.findElement(By.id("small-searchterms")).getAttribute("value");
//		System.out.println(search);
//		driver.findElement(By.id("small-searchterms")).sendKeys("Mobiles");
//		String after_search=driver.findElement(By.id("small-searchterms")).getAttribute("value");
//		System.out.println(after_search);
		
		//getCssValue()
		
//		String color=driver.findElement(By.linkText("Log in")).getCssValue("color");
//		System.out.println(color);
//		
//		String font=driver.findElement(By.partialLinkText("Shopping")).getCssValue("font-size");
//		System.out.println(font);
		
		//Verification methods
//		if(driver.findElement(By.partialLinkText("Digital")).isDisplayed())
//			driver.findElement(By.partialLinkText("Digital")).click();
//			Thread.sleep(2000);
		if(driver.findElement(By.id("newsletter-email")).isDisplayed())
		{
			driver.findElement(By.id("newsletter-email")).sendKeys("abc@gmail.com");
		}
		Thread.sleep(2000);
		
		if(driver.findElement(By.id("newsletter-subscribe-button")).isEnabled())
		{
			driver.findElement(By.id("newsletter-subscribe-button")).click();
		}
		Thread.sleep(2000);	
		
		driver.quit();
	}
	
}
