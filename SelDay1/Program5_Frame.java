package SelDay1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.*;

public class Program5_Frame {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.engineerdiaries.com/selenium");
		Thread.sleep(2000);
		WebElement frame1=driver.findElement(By.tagName("iFrame"));
		driver.switchTo().frame(frame1);
		driver.findElement(By.name("username")).sendKeys("GSIT");
		
		driver.switchTo().defaultContent();
		
		WebElement outerFrame=driver.findElement(By.id("outer"));
		driver.switchTo().frame(outerFrame);
		WebElement innerFrame=driver.findElement(By.id("inner"));
		driver.switchTo().frame(innerFrame);
		driver.findElement(By.id("input2")).sendKeys("Hello");
		Thread.sleep(2000);
		driver.switchTo().parentFrame();
		driver.findElement(By.id("input1")).sendKeys("Bye");
		
		WebElement inputBox=driver.findElement(By.id("input_text"));
		inputBox.clear();
		Thread.sleep(2000);
		inputBox.sendKeys("GSIT");

	}
	
	

}
