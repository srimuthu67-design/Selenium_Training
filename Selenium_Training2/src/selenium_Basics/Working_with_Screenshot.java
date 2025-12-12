package selenium_Basics;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Working_with_Screenshot {
	public static void main(String[] args) throws Exception {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		
		
		//Typecasting to access TakesScreenshot interface
		TakesScreenshot ts=(TakesScreenshot)driver;
		
		//Temporary Location
		File src=ts.getScreenshotAs(OutputType.FILE);
		
		//Destination File
		File dest=new File("./Screenshot/Homepage.png");
		
		//Copying from source to destination
		
		FileHandler.copy(src, dest);
		
		driver.quit();
		
	}

}
