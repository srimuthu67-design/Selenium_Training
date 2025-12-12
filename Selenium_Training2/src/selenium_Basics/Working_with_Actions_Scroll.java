package selenium_Basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Working_with_Actions_Scroll{
	public static void main(String[] args) throws Exception {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		//scrollByAmount()
		Actions action=new Actions(driver);
		Thread.sleep(2000);
		// action.scrollByAmount(0, 500).perform();
		
		//ScrollToElement()
		WebElement my_acc=driver.findElement(By.xpath("//a[@class='account']"));
		action.scrollToElement(my_acc).perform();
		
		Thread.sleep(1000);
		action.scrollByAmount(0, -500).perform();
		Thread.sleep(1000);
		
		driver.quit();
	}

}
