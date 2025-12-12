package selenium_Basics;

import org.openqa.selenium.chrome.ChromeDriver;

public class Browser_Methods {
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		System.setProperty("webdriver.firefox.driver", "./src/main/resources/geckodriver.exe");
		ChromeDriver driver=new ChromeDriver();
	}

}
