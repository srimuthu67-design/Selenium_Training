package selenium_Basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Workin_with_actions_DragandDrop {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///D:/draganddrop.html");
		
		Actions action=new Actions(driver);
		//Source Element
		WebElement element_from=driver.findElement(By.id("item1"));
		//Target Element
		WebElement element_to=driver.findElement(By.xpath("//div[contains(text(),'Fruit')]"));
		Thread.sleep(2000);
		//drag and drop action
		action.dragAndDrop(element_from, element_to).build().perform();
		Thread.sleep(2000);
		
		//Click and Hold method
		
		WebElement source=driver.findElement(By.id("item2"));
		WebElement target=driver.findElement(By.xpath("//div[contains(text(),'Animal')]"));
		action.clickAndHold(source).moveToElement(target).click().build().perform();
		
		Thread.sleep(2000);
		driver.quit();

	}

}
