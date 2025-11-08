package selenium_basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchBrowser {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\BrowserNov5\\chromedriver.exe");
		WebDriver  driver = new ChromeDriver();
		
		Thread.sleep(2000);
		
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.facebook.com");
		Thread.sleep(2000);
	//WebElement txtBox =	driver.findElement(By.id("email"));
	        //    txtBox.click();
		
	//	driver.findElement(By.id("email")).sendKeys("MS Dhoni");
	//	driver.findElement(By.name("email")).sendKeys("Virat Kohli");
		
	//	driver.findElement(By.linkText("Create a Page")).click();
	//	driver.findElement(By.partialLinkText("eate a Pag")).click();
		
	//	driver.findElement(By.xpath("//input[@id='email']")).sendKeys("Modi");
		
		//driver.get("https://www.google.com");
	//	driver.findElement(By.className("gLFyf")).sendKeys("selenium");
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
