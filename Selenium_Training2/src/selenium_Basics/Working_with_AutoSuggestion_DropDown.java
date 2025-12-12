package selenium_Basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Working_with_AutoSuggestion_DropDown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		WebElement search=driver.findElement(By.id("small-searchterms"));
		search.sendKeys("Comp");
		driver.findElement(By.
				xpath("//a[contains(text(),'Build your own expensive computer')]")).click();
		
		driver.quit();
	}

}
