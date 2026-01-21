package selenium;

import java.io.File;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class EnableExtensions {

	public static void main(String[] args) throws InterruptedException {

		ChromeOptions options=new ChromeOptions();
		File file=new File("D:\\SelectorsHub.crx");
		options.addExtensions(file);
			
		WebDriver driver=new ChromeDriver(options);
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));

		driver.get("https://www.leafground.com/window.xhtml");
//		String oldwindows= driver.getWindowHandle();

		
		
		
		
	}}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		//2. Find the number of opened tabs
		
		//4. Wait for 2 new tabs to open

	


