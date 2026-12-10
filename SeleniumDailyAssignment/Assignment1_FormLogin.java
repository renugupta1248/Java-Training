package SeleniumDailyAssignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.*;

public class Assignment1_FormLogin {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		ChromeDriver driver=new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://files.wiseapp.live/upload_files/6932afb3c05630afe5a997f1/upload_d3ff7925-9ebc-4df2-aeb7-4df8fd205090.html");
		Thread.sleep(2000);
		
		WebElement username=driver.findElement(By.id("username"));
		username.sendKeys("gsit");
		Thread.sleep(2000);
		
		WebElement password=driver.findElement(By.name("pass"));
		password.sendKeys("gsit@123");
		Thread.sleep(2000);
		
		List<WebElement> colors=driver.findElements(By.name("color"));
		//colors.get(0).click();
		
		 for (int i = 0; i < colors.size(); i++) {

	            colors.get(i).click();
		 } 
		 Thread.sleep(2000);
		 
		 WebElement loginButton=driver.findElement(By.id("loginBtn"));
		 loginButton.click();
		 Thread.sleep(2000);
		 
		 WebElement successMsg=driver.findElement(By.id("message"));
		 String text= successMsg.getText();
		 System.out.println(text);

	}
	

}
