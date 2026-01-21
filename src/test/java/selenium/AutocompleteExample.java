package selenium;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutocompleteExample {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));

		driver.get("https://jqueryui.com/autocomplete/");
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='demo-frame']")));
		
		driver.findElement(By.id("tags")).sendKeys("S");
		
		List<WebElement> options=driver.findElements(By.xpath("//ul[@id='ui-id-1']/li"));
		System.out.println(options.size());
		for (WebElement webElement : options) {
			
			if(webElement.getText().equalsIgnoreCase("JavaScript")) {
				webElement.click();
				System.out.println("JavaScript is Selected");
				break;
			}
			else {
				System.out.println("Other options");
			}
			
		}
		driver.quit();
	}

}
