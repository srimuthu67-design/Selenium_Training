package selenium_Basics;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Working_with_Find_Elements  {

	public static void main(String[] args) throws Exception {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///D:/dropdown.html");
		Thread.sleep(2000);
		
//		//get all the links on the webpage
//		List<WebElement> links=driver.findElements(By.xpath("//a"));
//		
//		//Iterate over the collection of links
//		for(int i=0;i<=links.size()-1;i++) {
//			String linktext=links.get(i).getText();
//			System.out.println(linktext);
//		}
//		
//		//Iterate on the list of links
//		for(WebElement element:links) {
//			String url=element.getAttribute("href");
//			System.out.println(url);
//		}
		
		 
//		List<WebElement> rate = driver.findElements(By.xpath("//input[@type='radio']"));
////		for(int i = 0;i<=rate.size()-1;i++) {
////			rate.get(i).click();
////			System.out.println(rate.get(i).isSelected());
////		}
//		
//		for(WebElement element:rate) {
//			element.click();
//			Thread.sleep(1000);
//		}
		
		//Select multiple element from multi select  dropdown
		WebElement car=driver.findElement(By.id("car-select"));
		Select obj=new Select(car);
		System.out.println(obj.isMultiple());
		obj.selectByIndex(4);
		Thread.sleep(2000);
		obj.selectByValue("bmw");
		Thread.sleep(2000);
		obj.selectByVisibleText("Audi");
		Thread.sleep(2000);
		
		//Deselect
//		obj.deselectByIndex(4);
//		Thread.sleep(2000);
//		obj.deselectByValue("bmw");
//		Thread.sleep(2000);
//		obj.deselectByVisibleText("Audi");
//		Thread.sleep(2000);
//		driver.quit();
		
		obj.deselectAll();
		Thread.sleep(2000);
			
		}

	}

