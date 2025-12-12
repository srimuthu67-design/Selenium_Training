package selenium_Basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.devtools.idealized.Javascript;

public class Working_with_JavaScript_Executor {
	public static void main(String[] args) throws Exception {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		
		//Type Cast of JavaScriptExecutor with driver instance
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("document.getElementById('newsletter-email').value='1234@gmail.com';");
		js.executeScript("document.getElementById('newsletter-subscribe-button').click();");
		Thread.sleep(2000);
		js.executeScript("document.getElementById('small-searchterms').value='books';");
		
		WebElement searchbtn=driver.findElement(By.xpath("//input[@type='submit']"));
		
		js.executeScript("arguments[0].click();",searchbtn);
	}

}
