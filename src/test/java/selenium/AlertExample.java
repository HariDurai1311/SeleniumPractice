package selenium;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AlertExample {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.leafground.com/alert.xhtml");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(10));
		
		//1. Simple Alert
		driver.findElement(By.id("j_idt88:j_idt91")).click();
		Alert alert=driver.switchTo().alert();
		Thread.sleep(3000);
		alert.accept();
		
		//. Confirm Alert
		driver.findElement(By.id("j_idt88:j_idt93")).click();
		Alert confirmalert=driver.switchTo().alert();
		Thread.sleep(3000);
		confirmalert.dismiss();
		
		// 3. Prompt Alert
		driver.findElement(By.id("j_idt88:j_idt104")).click();
		Alert promptalert=driver.switchTo().alert();
		Thread.sleep(3000);
		promptalert.sendKeys("Divisha");
		promptalert.accept();
		

        // 4. Sweet Alert – Simple Dialog
		driver.findElement(By.id("j_idt88:j_idt95")).click();
		//Alert Sweetalert=driver.switchTo().alert();
		//Thread.sleep(3000);
		//String text = Sweetalert.getText();
		//System.out.println(text);
		//wait.until(ExpectedConditions.visibilityOfElementLocated( By.xpath("//div[contains(@class,'ui-dialog')]")));

			// Click Dismiss button
			wait.until(ExpectedConditions.elementToBeClickable(
			    By.xpath("//span[text()='Dismiss']")
			)).click();
			
			 // 5. Sweet Alert – Confirmation
	        driver.findElement(By.id("j_idt88:j_idt106")).click();	              
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Yes']"))).click();
	        
	     // 6. Sweet Modal Dialog
	        driver.findElement(By.id("j_idt88:j_idt100")).click();	
	        //wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'ui-dialog')and contains(@style,'display: block')]\")));]")));
	       // wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(@class,'ui-dialog-titlebar-close')]")).click();
	           // wait.until(ExpectedConditions.visibilityOfElementLocated(	                    By.cssSelector("div.ui-dialog[style*='display: block']")));

	            // Close the modal
	            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='j_idt88:j_idt101']/div[1]/a"))).click();
	            
	            //WebElement closeBtn = driver.findElement(By.xpath("//a[contains(@class,'ui-dialog-titlebar-close')]"));

	            //((JavascriptExecutor) driver).executeScript("arguments[0].click();", closeBtn);
	            
	         // 7. Minimize and Maximize
	            //driver.findElement(By.xpath("//span[text()='Show']and [@class='ui-button-text ui-c']")).click();
	            
	            driver.findElement(By.id("j_idt88:j_idt111")).click();

	            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@class='ui-icon ui-icon-minus']")))
	                .click(); // Minimize

	            Thread.sleep(2000);

	            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@class='ui-icon ui-icon-plus']")))
	                .click(); // Maximize
	            
	            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//span[@class='ui-icon ui-icon-closethick'])[3]")))
                .click(); // close
	            
	          //*[@id="j_idt88:j_idt112"]/div[1]/a[1]/span

		    
		
		Thread.sleep(2000);
		
		driver.quit();
		
		
	}

}
