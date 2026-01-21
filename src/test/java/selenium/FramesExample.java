package selenium;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.WebDriverWait;

public class FramesExample {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));

		driver.get("https://www.leafground.com/frame.xhtml");
		//1. Click Me (Inside frame)
		driver.switchTo().frame(0);
		WebElement button1= driver.findElement(By.id("Click"));
		button1.click();
		String text1=button1.getText();
		System.out.println(text1);
		driver.switchTo().defaultContent();
		
		//2. Click Me (Inside Nested frame)
		driver.switchTo().frame(2);     // Outer frame (correct one)
		driver.switchTo().frame(0);     // Inner nested frame
		WebElement button2= driver.findElement(By.xpath("//button[text()='Click Me']"));
		button2.click();
		System.out.println(button2.getText());
		
		//3. How many frames in this page?
		driver.switchTo().defaultContent();
		List<WebElement> totalframes=driver.findElements(By.tagName("iframe"));
		System.out.println("Total number of frames : "+totalframes.size());		
		driver.quit();

	}

}
