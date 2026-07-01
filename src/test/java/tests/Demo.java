package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Demo {
	
	@Test
	public void run() throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver= new ChromeDriver();
		driver.get("https://mvnrepository.com/");
		driver.manage().window().maximize();
		//driver.findElement(By.xpath("//input[@role='searchbox']")).sendKeys("webdrivermanager");
		Thread.sleep(3000);
		
		
//		driver.findElement(By.linkText("WebDriverManager")).click();
//		Thread.sleep(3000);
		driver.close();
	}

}
