package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class EditExample {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.get("https://www.leafground.com/input.xhtml");
		
		driver.findElement(By.id("j_idt88:name")).sendKeys("Hari Durai");
		
		driver.findElement(By.id("j_idt88:j_idt91")).sendKeys(" City");
		
		boolean status= driver.findElement(By.xpath("(//div[@class='col-12'])[3]")).isEnabled();
		System.out.println("Verify if text box is disabled" + status);
		
		driver.findElement(By.id("j_idt88:j_idt95")).clear();
		
		String value = driver.findElement(By.id("j_idt88:j_idt97")).getAttribute("value");
		System.out.println(value);
		
		driver.findElement(By.id("j_idt88:j_idt99")).sendKeys("haridurai1311@gmail.com" + Keys.TAB);
		
		driver.findElement(By.id("j_idt88:j_idt101")).sendKeys("Captivus AI Tech pvt Ltd");
		
		driver.findElement(By.xpath("(//div[@class='ql-editor ql-blank'])[1]")).sendKeys("Captivus AI Tech pvt Ltd is new Startup ");
		
		Thread.sleep(3000);
		driver.findElement(By.id("j_idt106:thisform:age")).sendKeys(Keys.ENTER);
		
		String Errormsg=driver.findElement(By.id("j_idt106:thisform:j_idt110_error-detail")).getText();
		System.out.println(Errormsg);
	}

}
