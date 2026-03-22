package com.example.tests;

//http://bit.ly/1wacrrk
//http://bit.ly/28byEKc
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import io.appium.java_client.android.AndroidDriver;
public class Mobile_Web_Automation_WithoutTestNG {	
	static WebDriver driver;
	public static String baseUrl = "https://gointeract.io/";
	
	
	public static void main(String arr[]) throws MalformedURLException, InterruptedException 
	{
		/*File app= new File("apk-file-path");
		DesiredCapabilities capabilities= new DesiredCapabilities();
		capabilities.setCapability("deviceName", "your-device-name");
		capabilities.setCapability("platformVersion", "platform-version");
		capabilities.setCapability("platformName", "platform-name");
		capabilities.setCapability("app", app.getAbsolutePath());*/
		
		//File app= new File("apk-file-path");
		DesiredCapabilities capabilities= new DesiredCapabilities();
		capabilities.setCapability("BROWSER_NAME", "Chrome");
		capabilities.setCapability("deviceName", "Lenovo");
		capabilities.setCapability("platformVersion", "5.0");
		capabilities.setCapability("platformName", "Android");
		//capabilities.setCapability("app", app.getAbsolutePath());
		
		//Creating Android driver
		driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"),capabilities);
		
		//Opening URL
		driver.navigate().to(baseUrl + "/mobileweb/?interaction=de6131596996-8a7437229fda39e1-45e9&accountId=acc&appkey=c7eef597-3fc7-49ae-9a7f-badfb3d9c881");
	    Thread.sleep(5000);
	    
	    //Entering UserID & Password
	    driver.findElement(By.id("c32a389cfed0-f49b6ca4ace0033c-e5e2")).clear();
	    driver.findElement(By.id("c32a389cfed0-f49b6ca4ace0033c-e5e2")).sendKeys("40000002");
	    driver.findElement(By.id("3af26cba4343-b9b63b0b219eed35-4832")).clear();
	    driver.findElement(By.id("3af26cba4343-b9b63b0b219eed35-4832")).sendKeys("pass123");
	    
	    Thread.sleep(2000);
	    
	    //Click on Submit Button
	    driver.findElement(By.cssSelector("div.next-btn")).click();
	    
	    Thread.sleep(2000);
	    //Clicking on the HOME Icon
	    driver.findElement(By.cssSelector("div.jma-breadcrumb-home")).click();
	    
	    //Quit the Driver
		//driver.quit();
	}
}