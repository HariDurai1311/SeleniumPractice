package selenium;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DownloadExample {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));

		driver.get("https://www.leafground.com/file.xhtml");
		//button[@id='j_idt93:j_idt95']
		driver.findElement(By.xpath("//button[@id='j_idt93:j_idt95']")).click();
		Thread.sleep(3000);
		
		//C:\Users\hari.d\Downloads
		File filelocation=new File("C:\\Users\\hari.d\\Downloads");
		File[] totalfiles=filelocation.listFiles();
		for (File file : totalfiles) {
			
			if (file.getName().equalsIgnoreCase("TestLeaf Logo.png")) {
				System.out.println("File is downloaded");
				break;
			}
			else{
				System.out.println("Not downloaded");
			}}
		Thread.sleep(5000);
		driver.quit();
			
		}

	}


