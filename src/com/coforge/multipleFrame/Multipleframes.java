package com.coforge.multipleFrame;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import com.coforge.library.Reusability;
import com.coforge.utility.Helper;

public class Multipleframes {
public WebDriver driver;
	
	@Test
	public void Frames() throws InterruptedException {
		driver = Helper.startBrowser("GC");
		driver.navigate().to("file:///C:/MultipleFrames/iFrame.html");
		Thread.sleep(5000);
		Reusability.capturedScreenShot(driver, "1. Launch Application");
		
		int framesNumber = driver.findElements(By.tagName("iframe")).size();
		System.out.println("Number of frames: "+ framesNumber);
		
		driver.switchTo().frame("EasyCalculation");
		driver.get("https://www.login.hiox.com/login?referrer=easycalculation.com");
		driver.manage().window().maximize();
		driver.findElement(By.id("log_email")).sendKeys("8556863477");
		driver.findElement(By.id("log_password")).sendKeys("mrkhan@123");
		driver.findElement(By.xpath("//input[@name='log_submit']")).click();
		Reusability.capturedScreenShot(driver, "2. Launch Application");
		
		
		
		driver.navigate().to("file:///C:/MultipleFrames/iFrame.html");
		Thread.sleep(5000);
		driver.findElement(By.xpath("/html/body/iframe[1]")).click();
		
		
		
		driver.navigate().to("https://selenium.dev/");
		driver.findElement(By.xpath("//*[@id=\"main_navbar\"]/ul/li[3]/a/span")).click();
		Thread.sleep(5000);
		driver.navigate().to("file:///C:/MultipleFrames/iFrame.html");
		
 
		
		driver.switchTo().frame("Swag Labs");
		driver.navigate().to("https://www.saucedemo.com/");
		driver.findElement(By.xpath("/html/body")).click();
		Thread.sleep(5000);
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.name("password")).sendKeys("secret_sauce");
		driver.findElement(By.xpath("//input[@id='login-button']")).click();
		Reusability.capturedScreenShot(driver, "3. Close Application");
		driver.quit();
		
		
		
		
		
	}
}
