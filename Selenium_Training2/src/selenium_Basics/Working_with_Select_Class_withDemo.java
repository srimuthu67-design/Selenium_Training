package selenium_Basics;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Working_with_Select_Class_withDemo {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub

		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		driver.findElement(By.partialLinkText("Apparel")).click();
		Thread.sleep(2000);
		
//		WebElement sort = driver.findElement(By.id("products-orderby"));
//		Select obj1=new Select(sort);
//		obj1.selectByIndex(2);
//		Thread.sleep(2000);
//		
//		WebElement size = driver.findElement(By.id("products-pagesize"));
//		Select obj2=new Select(size);
//		obj2.selectByVisibleText("12");
//		Thread.sleep(2000);
//		
		WebElement view=driver.findElement(By.id("products-viewmode"));
		Select obj3=new Select(view);
//		obj3.selectByVisibleText("List");
//		
		//getOptions() method.
		List<WebElement> sort_option = obj3.getOptions();
		
		for(WebElement value:sort_option)
			System.out.println(value.getText());
		Thread.sleep(1000);
		
//		//To Find Dropdown is  multiselect
//		WebElement sort = driver.findElement(By.id("products-orderby"));
//		Select obj1=new Select(sort);
//		System.out.println(obj1.isMultiple());
		
//		driver.quit();
	}

}
