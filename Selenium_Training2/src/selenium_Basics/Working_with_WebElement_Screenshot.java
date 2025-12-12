package selenium_Basics;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Working_with_WebElement_Screenshot {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//Search Textfield
		
		WebElement search=driver.findElement(By.id("small-searchterms"));
		WebElement search_button=driver.findElement(By.xpath("//input[@type='submit']"));
		
		//Type Cast
		TakesScreenshot ts=(TakesScreenshot)driver;	
		
		//Takes Screenshot
		File src=search.getScreenshotAs(OutputType.FILE);
		File src_btn=search_button.getScreenshotAs(OutputType.FILE);
		
		//Create Destination path
		File dest_Search=new File("./Screenshot/Search_TextField.png");
		File dest_btn=new File("./Screenshot/Search_button.png");
		
		//Copying 
		FileHandler.copy(src, dest_Search);
		FileHandler.copy(src_btn, dest_btn);
		
		driver.quit();
	}

}
