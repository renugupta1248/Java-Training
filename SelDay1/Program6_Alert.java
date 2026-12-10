package SelDay1;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program6_Alert {
	
	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.engineerdiaries.com/selenium");
		Thread.sleep(2000);
		
		driver.findElement(By.id("alert")).click();
		Thread.sleep(2000);
		Alert alertBox=driver.switchTo().alert();
		System.out.println(alertBox.getText());
		Thread.sleep(2000);
		alertBox.accept();
		
		driver.findElement(By.id("confirm")).click();
		Thread.sleep(2000);
		Alert confirmBox=driver.switchTo().alert();
		System.out.println(confirmBox.getText());
		Thread.sleep(2000);
		confirmBox.dismiss();
		
		driver.findElement(By.id("prompt")).click();
		Thread.sleep(2000);
		Alert promptBox=driver.switchTo().alert();
		System.out.println(promptBox.getText());
		promptBox.sendKeys("GSIT");
		Thread.sleep(2000);
		promptBox.accept();
		
		
		
	}

}
