package selenium;

import java.time.Duration;
import java.util.List;

//import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
//import org.openqa.selenium.interactions.Actions;

public class ButtonExample {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.get("https://www.leafground.com/button.xhtml");
		
		 // 1. Click and confirm title
			driver.findElement(By.xpath("(//span[@class='ui-button-text ui-c'])[1]")).click();
			System.out.println("Page Title After Click: " +driver.getTitle());
			driver.navigate().back();
			
			 // 2. Confirm if the button is disabled
			boolean status= driver.findElement(By.id("j_idt88:j_idt92")).isEnabled();
			System.out.println("Verify if text box is Enabled" + status);
			
			// 3. Find the position of the Submit button
		int Xvalue=driver.findElement(By.xpath("(//span[@class='ui-button-text ui-c'])[3]")).getLocation().getX();
		int Yvalue=driver.findElement(By.xpath("(//span[@class='ui-button-text ui-c'])[3]")).getLocation().getY();
		System.out.println("X value is " +  Xvalue);
		System.out.println("Y value is " +  Yvalue);
		
		// 4. Find height and width of Submit button
		int height=driver.findElement(By.xpath("(//span[@class='ui-button-text ui-c'])[5]")).getSize().height;
		int width=driver.findElement(By.xpath("(//span[@class='ui-button-text ui-c'])[5]")).getSize().width;
		System.out.println("Height value is " +  height);
		System.out.println("Width value is " +  width);
		
		// 5. Mouseover and confirm color change
		//String beforeColor = driver.findElement(By.xpath("(//span[text()='Success'])[1]")).getCssValue("background-color");
		//WebElement successBtn = driver.findElement(By.xpath("(//span[text()='Success'])[1]"));
        WebElement successBtn = driver.findElement(By.xpath("//button/span[text()='Success']/parent::button"));
        String beforeColor = successBtn.getCssValue("background-color");

        Actions builder = new Actions(driver);
        builder.moveToElement(successBtn).perform();

        String afterColor = successBtn.getCssValue("background-color");
        System.out.println("Color Before Hover: " + beforeColor);
        System.out.println("Color After Hover: " + afterColor);
        
        // 6. Click Image button
        driver.findElement(By.xpath("//button/span[text()='Image']")).click();

        // Click any hidden button after image expands
        // driver.findElement(By.xpath("//button[@aria-hidden='false']")).click();
        //driver.findElement(By.xpath("(//span[@class='ui-button-text ui-c'])[7]")).click();
		driver.findElement(By.id("j_idt88:j_idt102:j_idt104")).click();
		
		// 7. Find the number of rounded buttons
		List<WebElement> roundedBtns = driver.findElements(By.xpath("//button[contains(@class,'rounded')]"));
        System.out.println("Number of Rounded Buttons: " + roundedBtns.size());
		
        // 8. Find Save button color
		String backgroundcolor=driver.findElement(By.xpath("//button/span[text()='Save']/parent::button")).getCssValue("background-color");
		System.out.println("The background color is " + backgroundcolor);
		
		// Close browser
        //driver.close();

		
		
		
	
		
		//Actions action=new Actions(driver);
		//action.moveToElement(By.id("j_idt88:j_idt100"))action.build().perform().get
		
	}

}
