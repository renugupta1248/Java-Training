package SeleniumDailyAssignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.support.ui.Select;

public class Assignment2_Frame {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://files.wiseapp.live/upload_files/6932afb3c05630afe5a997f1/upload_bf5a5ffc-199b-4418-bd12-3831fe417c43.html");
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		WebElement frame1=driver.findElement(By.id("colorFrame"));
		driver.switchTo().frame(frame1);
		
		WebElement dropDown=driver.findElement(By.id("colorDropdown"));
		Select selectColour=new Select(dropDown);
		selectColour.selectByValue("green");
		Thread.sleep(2000);
		

	}

}
