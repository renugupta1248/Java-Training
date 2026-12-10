package SeleniumDailyAssignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.* ;

public class Assignment6_XPath {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://files.wiseapp.live/upload_files/6932afb3c05630afe5a997f1/upload_a3464ada-0e0f-48ba-b245-cb7e0cb2d1b4.html");
		
		WebElement name=driver.findElement(By.xpath("//span[text()='Rahul Sharma']"));	
		Thread.sleep(2000);
		
		WebElement price=driver.findElement(By.xpath("//*[@class=\"price\"]"));
		Thread.sleep(2000);
		
		WebElement laptop=driver.findElement(By.xpath("//h3[starts-with(text(),'Lap')]"));
		Thread.sleep(2000);
		
		WebElement table=driver.findElement(By.xpath("//td[text()='Java']/ancestor::table"));
		Thread.sleep(2000);
		
		WebElement label=driver.findElement(By.xpath("//label[contains(text(),'I agree')]"));
		Thread.sleep(2000);
		
		WebElement checkbox=driver.findElement(By.xpath("//input[@type=\"checkbox\"]"));
		checkbox.click();
		
		

	}

}
