package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TooltipExample {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));

		driver.get("https://jqueryui.com/tooltip/");
		driver.switchTo().frame(driver.findElement(By.cssSelector(".demo-frame")));
		//Actions actions=new Actions(driver);
		WebElement tooltip=driver.findElement(By.id("age"));
		tooltip.click();
		//actions.moveToElement(tooltip).perform();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement tooltip1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ui-tooltip")));
		//new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.attributeToBeNotEmpty(tooltip, "title"));
		//String tooltipText = tooltip.getAttribute("title");
        //System.out.println("Tooltip text: " + tooltipText);
		
		String tooltipText = tooltip1.getText();
		System.out.println("Tooltip text: " + tooltipText);
       

driver.quit();
		//driver.quit();
		
	}
}
