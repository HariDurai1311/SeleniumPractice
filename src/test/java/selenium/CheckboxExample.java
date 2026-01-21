package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckboxExample {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		
		driver.get("https://www.leafground.com/checkbox.xhtml");
		//1. Basic Checkbox
		driver.findElement(By.xpath("//*[@id='j_idt87:j_idt89']/div[2]")).click();
		
		//2. Notification
		driver.findElement(By.xpath("//*[@id='j_idt87:j_idt91']/div[2]")).click();
		
		//3. Choose your favorite language(s)
		WebElement javas = driver.findElement(By.xpath("//label[@for='j_idt87:basic:0']"));
		javas.click();
		WebElement pythons = driver.findElement(By.xpath("//label[@for='j_idt87:basic:1']"));
		pythons.click();
		WebElement others = driver.findElement(By.xpath("//label[@for='j_idt87:basic:4']"));
		others.click();
		
		// 4. Tri State Checkbox
		
		WebElement tickmark = driver.findElement(By.xpath("//div[@id='j_idt87:ajaxTriState']"));
		tickmark.click();
		
		WebElement crossmark = driver.findElement(By.xpath("//div[@id='j_idt87:ajaxTriState']"));
		crossmark.click();
		
		WebElement unchecked = driver.findElement(By.xpath("//div[@id='j_idt87:ajaxTriState']"));
		unchecked.click();
		
		// 5. Toggle Switch
		
		WebElement Toggleon = driver.findElement(By.xpath("//div[@class='ui-toggleswitch-slider']"));
		Toggleon.click();
		
		// 6. Verify if check box is disabled
		
		WebElement Checkbox = driver.findElement(By.xpath("//div[@id='j_idt87:j_idt102']"));
		Boolean status=Checkbox.isEnabled();
		System.out.println("Whether check box is disabled: "+ status);
		
		// 7. Select Multiple
		driver.findElement(By.xpath("//div[@id='j_idt87:multiple']")).click();
		//li[@data-item-value='Miami']
		WebElement Miami = driver.findElement(By.xpath("//*[@id='j_idt87:multiple_panel']/div[2]/ul/li[1]/div/div[2]"));
		Miami.click();
		
		WebElement Paris = driver.findElement(By.xpath("(//div[@class='ui-chkbox-box ui-widget ui-corner-all ui-state-default'])[6]"));
		Paris.click();
		
		
		WebElement closebtn = driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-close']"));
		closebtn.click();
		//span[@class='ui-icon ui-icon-circle-close'])
		
		Thread.sleep(3000);
		driver.quit();

	}

}
