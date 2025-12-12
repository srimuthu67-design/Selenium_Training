package selenium_Basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Testcase {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		driver.findElement(By.linkText("Register")).click();
		
		driver.findElement(By.id("gender-female")).click();
		driver.findElement(By.id("FirstName")).sendKeys("Navirah");
		driver.findElement(By.id("LastName")).sendKeys("Shree");
		driver.findElement(By.id("Email")).sendKeys("srimuthu67@gmail.com");
		
		driver.findElement(By.id("Password")).sendKeys("Suresh@123");
		driver.findElement(By.id("ConfirmPassword")).sendKeys("Suresh@123");
		driver.findElement(By.id("register-button")).click();
		driver.quit();
		
	}

}
