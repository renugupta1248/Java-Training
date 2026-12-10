package SelDay1;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program8_Tab {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("file:///C:/Users/mangu/Downloads/page1.html");
		Thread.sleep(2000);
		driver.findElement(By.xpath("/html/body/button")).click();
		Thread.sleep(2000);
		Set<String>windows=driver.getWindowHandles();
		
		for(String win:windows) {
			Thread.sleep(2000);
			driver.switchTo().window(win);
			String title=driver.getTitle();
			if(title.contains("Separate")) {
				Thread.sleep(2000);
				driver.close();
			}
		}
		

	}

}
