package SelDay1;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Program9_Actions {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		ChromeDriver driver=new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.engineerdiaries.com/selenium");
		Thread.sleep(2000);
		WebElement hover=driver.findElement(By.xpath("//*[@id=\"root\"]/div[4]/div/div/section[11]/div/div"));
		Actions act=new Actions(driver);
		act.moveToElement(hover).perform();
		Thread.sleep(2000);
		WebElement rightClick=driver.findElement(By.xpath("//*[@id=\"root\"]/div[4]/div/div/section[12]/div/div"));
		act.contextClick(rightClick).perform();
		Thread.sleep(2000);
		WebElement dblclick=driver.findElement(By.xpath("//*[@id=\"root\"]/div[4]/div/div/section[13]/div/div"));
		act.doubleClick(dblclick).perform();
		Thread.sleep(2000);
		WebElement drag=driver.findElement(By.id("draggable"));
		WebElement drop=driver.findElement(By.xpath("//*[@id=\"root\"]/div[4]/div/div/section[15]/div/div/div[2]"));
		act.dragAndDrop(drag, drop).perform();
		Thread.sleep(2000);
		
		WebElement textarea=driver.findElement(By.tagName("textarea"));
		act.keyDown(Keys.SHIFT).perform();
		textarea.sendKeys("hello");
		act.keyUp(Keys.SHIFT).perform();
		textarea.sendKeys(" bye");
		
		Thread.sleep(2000);
		
		act.keyDown(Keys.CONTROL).sendKeys("a")
		.keyUp(Keys.CONTROL)
		.build().perform();
		
		Thread.sleep(2000);
		
		driver.switchTo().newWindow(WindowType.TAB);
		

	}

}
