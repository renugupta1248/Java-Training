package SelDay1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.support.ui.*;

public class Program4_Form {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		ChromeDriver driver=new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.engineerdiaries.com/selenium");
		Thread.sleep(5000);
		
		WebElement countryTag=driver.findElement(By.id("country"));
		Select countrySelect=new Select(countryTag);
		countrySelect.selectByValue("china");
		Thread.sleep(2000);
		countrySelect.selectByVisibleText("France");
		Thread.sleep(2000);
		countrySelect.selectByIndex(12);
		List<WebElement>programmingLang=driver.findElements(By.name("programmingLang"));
		programmingLang.get(0).click();
		Thread.sleep(2000);
		programmingLang.get(3).click();
		Thread.sleep(2000);
		
		List<WebElement>genderList=driver.findElements(By.name("gender"));
		genderList.get(1).click();
		Thread.sleep(2000);
		
		WebElement inputBox=driver.findElement(By.id("input_text"));
		inputBox.clear();
		Thread.sleep(2000);
		inputBox.sendKeys("GSIT");
		

	}
	
	

}
