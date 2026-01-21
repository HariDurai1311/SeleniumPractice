package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DroppableExample {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));

		driver.get("https://www.leafground.com/drag.xhtml");
		
		WebElement From= driver.findElement(By.id("form:drag_content"));
		WebElement To= driver.findElement(By.id("form:drop_content"));
		Actions action=new Actions(driver);
		//action.dragAndDrop(From, To).build().perform();
		action.clickAndHold(From).moveToElement(To).release(To).build().perform();
		
		WebElement From1= driver.findElement(By.id("form:conpnl_header"));
		WebElement To1= driver.findElement(By.id("form:conpnl"));
		action.dragAndDrop(From1, To1).build().perform();
		action.clickAndHold(From1).moveToElement(To1).release(To1).build().perform();
		
		

	}

}
