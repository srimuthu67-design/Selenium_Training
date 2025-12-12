package Practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practicing_Webelement_methods {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.myntra.com/");
		
		//Actions
		//driver.findElement(By.tagName("input")).sendKeys("Sarees");
		
		//driver.findElement(By.tagName("input")).clear();
		//driver.findElement(By.tagName("input")).submit();-->Not Work for Text boxes.
		
		//Getters
		System.out.println(driver.findElement(By.tagName("input")).getText());
		System.out.println(driver.findElement(By.tagName("input")).getAttribute("class"));
		System.out.println(driver.findElement(By.tagName("input")).getCssValue("color"));
		
		//Verification
		System.out.println(driver.findElement(By.tagName("input")).isDisplayed());
		System.out.println(driver.findElement(By.tagName("input")).isEnabled());
		
		//Used for radio button and Checkbox for verification
		System.out.println(driver.findElement(By.tagName("input")).isSelected());

		Thread.sleep(1000);
		
		driver.quit();
		
		

	}

}
