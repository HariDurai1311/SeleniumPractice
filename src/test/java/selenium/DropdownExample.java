package selenium;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
//import org.openqa.selenium.support.ui.WebDriverWait;

public class DropdownExample {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.get("https://www.leafground.com/select.xhtml");

		// 1. Select your favorite UI automation tool
		WebElement dropdown1= driver.findElement(By.xpath("//select[@class='ui-selectonemenu']"));
		Select drpdown1=new Select(dropdown1);
		drpdown1.selectByIndex(1);
		
		//Number of Options
		List<WebElement> listofOption = drpdown1.getOptions();
		int size = listofOption.size();
		System.out.println(size);


		// 2. Choose the Course (PrimeFaces dropdown) and multiple options
		driver.findElement(By.xpath("//input[@id='j_idt87:auto-complete_input']")).sendKeys("Selenium");
		//driver.findElement(By.xpath("//label[text()='Choose Course']")).click();
		driver.findElement(By.xpath("//li[@data-item-value='Selenium WebDriver']")).click();
		driver.findElement(By.xpath("//input[@id='j_idt87:auto-complete_input']")).sendKeys("JMeter");
		driver.findElement(By.xpath("//li[@data-item-value='JMeter']")).click();
		
		//driver.findElement(By.xpath("//li[@data-item-value='Selenium WebDriver']")).click();

		// 3. Choose preferred Country
		driver.findElement(By.xpath("//label[@id='j_idt87:country_label']")).click();
		driver.findElement(By.xpath("//li[@id='j_idt87:country_3']")).click();

		Thread.sleep(5000);
		// 4. After selecting country, choose a city and confirm dynamic load
		driver.findElement(By.xpath("//label[@id='j_idt87:city_label']")).click(); 
		driver.findElement(By.xpath("//li[@id='j_idt87:city_2']")).click();

		// 5. Choose language randomly



		// 6. Select "Two" irrespective of chosen language






	}

}
