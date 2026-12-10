package SelDay1;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program7_WindowHandling {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		ChromeDriver driver=new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.engineerdiaries.com/selenium");
		Thread.sleep(2000);
		String parentWin=driver.getWindowHandle();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"root\"]/div[4]/div/div/section[16]/div/div/div/button[1]")).click();
		Thread.sleep(2000);
		driver.switchTo().window(parentWin);
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"root\"]/div[4]/div/div/section[16]/div/div/div/button[2]")).click();
		Thread.sleep(2000);
		driver.switchTo().window(parentWin);
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"root\"]/div[4]/div/div/section[16]/div/div/div/button[3]")).click();
		Thread.sleep(2000);
		driver.switchTo().window(parentWin);
		
		Set<String>windows=driver.getWindowHandles();
		for(String win:windows) {
			Thread.sleep(2000);
			driver.switchTo().window(win);
			String title=driver.getTitle();
			if(title.contains("Google")) {
				Thread.sleep(2000);
				driver.close();
			}
		}
		

	}

}
