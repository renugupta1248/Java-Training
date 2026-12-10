package SeleniumDailyAssignment;

import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment3_Alert {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://files.wiseapp.live/upload_files/6932afb3c05630afe5a997f1/upload_845984b1-ad93-430a-846d-78099578ebbe.html");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		driver.findElement(By.id("simpleAlert")).click();
		Thread.sleep(2000);
		Alert simpleAlert=driver.switchTo().alert();
		System.out.println(simpleAlert.getText());
		simpleAlert.accept();
		
		driver.findElement(By.name("confirmAlert")).click();
		Thread.sleep(2000);
		Alert confirmAlert=driver.switchTo().alert();
		System.out.println(confirmAlert.getText());
		confirmAlert.dismiss();
		
		List<WebElement> buttons=driver.findElements(By.tagName("button"));
		buttons.get(2).click();
		Alert promptAlert=driver.switchTo().alert();
		System.out.println(promptAlert.getText());
		String name="Renu Gupta";
		promptAlert.sendKeys(name);
		promptAlert.accept();
		
		WebElement result=driver.findElement(By.id("result"));
		String actualText=result.getText();
		System.out.println(actualText);
		String expectedText="Hello Renu Gupta";
		
		if(actualText.equals(expectedText)) {
			System.out.println("Hello "+name+ " Result is verified");
		}else {
			System.out.println("Result is not verified");
				
			
		}	
		

	}

}
