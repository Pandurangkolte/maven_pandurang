package testscript_practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class FirstTestMaven {

	@Test
	public void loginTest() {
		WebDriver driver = new ChromeDriver();
		driver.get("http://automationbykrishna.com/index.html");
		driver.manage().window().maximize();
		
		String title = driver.getTitle();
		System.out.println(title);;
	}
	
	
}
