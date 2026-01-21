package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;

public class RadiobuttonExample {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		
		driver.get("https://www.leafground.com/radio.xhtml");
		
		 // 1. Select your favourite browser		
		driver.findElement(By.xpath("(//span[@class='ui-radiobutton-icon ui-icon ui-icon-blank ui-c'])[9]")).click();
		
		 // 2. Find the default selected radio		
		WebElement chromeSelected=driver.findElement(By.xpath("(//span[@class='ui-radiobutton-icon ui-icon ui-icon-blank ui-c'])[16]"));
		WebElement FirefoxSelected=driver.findElement(By.xpath("(//span[@class='ui-radiobutton-icon ui-icon ui-icon-blank ui-c'])[17]"));
		WebElement SafariSelected=driver.findElement(By.xpath("//h5[text()='Find the default select radio button']/following::input[@type='radio'][@checked]"));
		//WebElement SafariSelected=driver.findElement(By.xpath("*[@id=\"j_idt87:console2\"]/tbody/tr/td[3]/div/div[2]"));
		//*[@id="j_idt87:console2"]/tbody/tr/td[3]/div/div[2]
		WebElement EdgeSelected=driver.findElement(By.xpath("(//span[@class='ui-radiobutton-icon ui-icon ui-icon-blank ui-c'])[18]"));
		
		//wait.until(ExpectedConditions.elementToBeSelected(By.xpath("*[@id=\\\"j_idt87:console2\\\"]/tbody/tr/td[3]/div/div[2]")));
		
		Boolean status1 = chromeSelected.isSelected();
		Boolean status2 = FirefoxSelected.isSelected();
		Boolean status3 = SafariSelected.isSelected();
		Boolean status4 = EdgeSelected.isSelected();
		
		System.out.println("Chrome is selected "+status1);
		System.out.println("Firefox is selected "+status2);
		System.out.println("Safari is selected "+status3);
		System.out.println("Edge is selected "+status4);
		
		//3.Unselectable and select chennai
		driver.findElement(By.xpath("//label[@for='j_idt87:city2:0']")).click();
		System.out.println("Chennai is selected");
		
		//4. Select age group only if not selected
		WebElement age1to20=driver.findElement(By.xpath("//*[@id=\"j_idt87:age\"]/div/div[2]/div/div[2]"));
		WebElement age21to40=driver.findElement(By.xpath("//h5[text()='Select the age group (only if not selected)']/following::input[@type='radio'][@checked]"));
		WebElement age41to60=driver.findElement(By.xpath("//*[@id=\"j_idt87:age\"]/div/div[3]/div/div[2]"));
		
		Boolean status5 = age1to20.isSelected();
		Boolean status6 = age21to40.isSelected();
		Boolean status7 = age41to60.isSelected();
		
		System.out.println("age1to20 "+status5);
		System.out.println("age21to40 "+status6);
		System.out.println("age41to60 "+status7);

		
		/*if (age1to20.isSelected())
		{
			age1to20.click();
		}
		
		if (age21to40.isSelected())
		{
			age21to40.click();
		}
		
		if (age41to60.isSelected())
		{
			age41to60.click();
		}*/
		
		
        if(status6.equals(true)) 
        		{
        	System.out.println("21-40 Years is selected by default");

        } 
		driver.quit();
		
		
		
	}

}
