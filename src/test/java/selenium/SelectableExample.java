package selenium;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
//import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SelectableExample {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));

		driver.get("https://jqueryui.com/selectable/");
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='demo-frame']")));
		
		List<WebElement> selectable=driver.findElements(By.xpath("//ol[@class='ui-selectable']/li"));
		
		int size=selectable.size();
		System.out.println(size);
		
		//1.1st Method
		Actions actions=new Actions(driver);
		actions.clickAndHold(selectable.get(0));
		actions.clickAndHold(selectable.get(3));
		actions.clickAndHold(selectable.get(5));
		actions.clickAndHold(selectable.get(6));
		actions.build().perform();
		
		//2. 2nd Method
		/*Actions actions=new Actions(driver);
		actions.keyDown(Keys.CONTROL).click(selectable.get(0)).click(selectable.get(3)).click(selectable.get(5)).build().perform();*/
		
		driver.quit();
	}

}
