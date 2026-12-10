package SeleniumDailyAssignment;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment4_Tab {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		ChromeDriver driver=new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://files.wiseapp.live/upload_files/6932afb3c05630afe5a997f1/upload_4b0b4df8-a360-4fbb-8b55-2eb485b694c1.html");
		
		String parentWin=driver.getWindowHandle();
		Thread.sleep(2000);
		String parentWinTitle=driver.getTitle();
		System.out.println(parentWinTitle);
		driver.findElement(By.id("openWindow")).click();
		Thread.sleep(2000);
	
		Set<String>windows=driver.getWindowHandles();
		for(String win:windows) {
			Thread.sleep(2000);
			driver.switchTo().window(win);
			String title=driver.getTitle();
			System.out.println(title);
		}
		driver.findElement(By.id("username")).sendKeys("renu@gmail.com");
		driver.findElement(By.id("password")).sendKeys("Renu@123");
		driver.findElement(By.id("submitBtn")).click();
		String Result=driver.findElement(By.id("result")).getText();
		System.out.println(Result);
		Thread.sleep(2000);
		
		driver.switchTo().window(parentWin);
		
		
		/*String parentWin=driver.getWindowHandle();
		Thread.sleep(2000);
		driver.findElement(By.id("openWindow")).click();
		Thread.sleep(2000);
		driver.switchTo().window(parentWin);*/
		
		
		
		

	}

}
