package selenium_Basics;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Working_with_Select_Class {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub

		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///D:/dropdown.html");
		
//		//Identify the drop down list
//		WebElement fruit=driver.findElement(By.id("fruit-select"));
//		
//		
//		//Create an object for select class
//		Select obj=new Select(fruit);
//	    Thread.sleep(1000);
//		
//		//Select by Visible Text
//		obj.selectByVisibleText("Apple");
//		Thread.sleep(1000);
//		
//		//Select by value
//		obj.selectByValue("mango");
//		Thread.sleep(1000);
//		
//		//Select by index
//		obj.selectByIndex(4);
//		Thread.sleep(1000);
		
		WebElement car=driver.findElement(By.id("car-select"));
		
		Select obj1=new Select(car);
		obj1.selectByIndex(4);
		Thread.sleep(1000);
		
		obj1.selectByValue("bmw");
		Thread.sleep(1000);
		
		
		obj1.selectByVisibleText("Audi");
		Thread.sleep(1000);
		
		WebElement name=obj1.getFirstSelectedOption();
		
		System.out.println(name);
		System.out.println(name.getText());
		
		obj1.deselectByIndex(4);
		Thread.sleep(1000);
		
		obj1.deselectByValue("bmw");
		Thread.sleep(1000);
		
		obj1.deselectByVisibleText("Audi");
		Thread.sleep(1000);
		
		driver.quit();
	}

}
