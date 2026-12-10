package SeleniumDailyAssignment;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment5_Slider {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		ChromeDriver driver=new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.engineerdiaries.com/selenium");
		Thread.sleep(2000);
		
		WebElement left=driver.findElement(By.className("thumb-left"));
		WebElement right=driver.findElement(By.className("thumb-right"));
		
		for (int i=1; i<=30;i++) 
			left.sendKeys(Keys.ARROW_RIGHT);
			
			Thread.sleep(2000);
			
			for (int i=1; i<=20;i++) 
				left.sendKeys(Keys.ARROW_LEFT);

	}

}
