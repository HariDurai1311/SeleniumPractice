package selenium;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WindowsHandlingExample {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));

		driver.get("https://www.leafground.com/window.xhtml");
		String oldwindows= driver.getWindowHandle();

		//1. Click and Confirm new Window Opens
		WebElement Clicknewwindows=driver.findElement(By.id("j_idt88:new"));
		Clicknewwindows.click();
		//String oldwindows= driver.getWindowHandle();
	
	
		Set<String> handles=driver.getWindowHandles();
		for (String newwindow : handles) {
			driver.switchTo().window(newwindow);
		}
		
		String title=driver.getTitle();
		String url=driver.getCurrentUrl();
		
		System.out.println(url);
		System.out.println(title);
		
		driver.findElement(By.id("menuform:j_idt40")).click();
		driver.findElement(By.xpath("(//*[text()='Text Box'])[1]")).click();
		driver.close();
		driver.switchTo().window(oldwindows);
		
		//2. Find the number of opened tabs
		/*WebElement OpenMultiplewindows=driver.findElement(By.id("j_idt88:j_idt91"));
		OpenMultiplewindows.click();
		int NumberofWindows=driver.getWindowHandles().size();
		System.out.println("Number of Windows Opended : " +NumberofWindows);
		driver.close();
		
		//3. Close all windows except Primary
		WebElement ClosewindowsexceptPrimary=driver.findElement(By.id("j_idt88:j_idt93"));
		ClosewindowsexceptPrimary.click();
		
		Set<String> allhandles=driver.getWindowHandles();
		for (String allwindows : allhandles) {
			if (!allwindows.equals(oldwindows)) {
				driver.switchTo().window(allwindows);
				driver.close();
							}}*/
		
		//4. Wait for 2 new tabs to open
		//driver.findElement(By.xpath("//*[text()='Open with delay']")).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[text()='Open with delay']"))).click();
		Thread.sleep(3000);
		Set<String> newwindows=driver.getWindowHandles();
		for (String newhandles : newwindows) {
			driver.switchTo().window(newhandles);
			String titlenew=driver.getTitle();
			System.out.println(titlenew);
			String newurl=driver.getCurrentUrl();
			
			System.out.println(newurl);
			
		}
		
		driver.quit();
		}
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		//2. Find the number of opened tabs
		
		//4. Wait for 2 new tabs to open

	


