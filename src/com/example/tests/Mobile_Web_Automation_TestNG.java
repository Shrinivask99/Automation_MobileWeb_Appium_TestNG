package com.example.tests;

import java.util.regex.Pattern;
import java.net.URL;
import java.util.concurrent.TimeUnit;
import org.testng.annotations.*;

import io.appium.java_client.android.AndroidDriver;

import static org.testng.Assert.*;
import org.openqa.selenium.*;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.Select;

public class Mobile_Web_Automation_TestNG {
	private WebDriver driver;
	private String baseUrl = "https://gointeract.io/";
	private boolean acceptNextAlert = true;
	private StringBuffer verificationErrors = new StringBuffer();

	@BeforeClass(alwaysRun = true)
	public void setUp() throws Exception {
		//driver = new FirefoxDriver();

		//driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		DesiredCapabilities capabilities= new DesiredCapabilities();
		capabilities.setCapability("BROWSER_NAME", "Chrome");
		capabilities.setCapability("deviceName", "Lenovo");
		capabilities.setCapability("platformVersion", "5.0");
		capabilities.setCapability("platformName", "Android");
		//capabilities.setCapability("app", app.getAbsolutePath());

		driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"),capabilities);
	}

	@Test
	public void test() throws Exception {

		//Opening URL
		driver.navigate().to(baseUrl + "/mobileweb/?interaction=de6131596996-8a7437229fda39e1-45e9&accountId=acc&appkey=c7eef597-3fc7-49ae-9a7f-badfb3d9c881");
		Thread.sleep(5000);

		//Entering UserID & Password
		driver.findElement(By.id("c32a389cfed0-f49b6ca4ace0033c-e5e2")).clear();
		driver.findElement(By.id("c32a389cfed0-f49b6ca4ace0033c-e5e2")).sendKeys("40000002");
		driver.findElement(By.id("3af26cba4343-b9b63b0b219eed35-4832")).clear();
		driver.findElement(By.id("3af26cba4343-b9b63b0b219eed35-4832")).sendKeys("pass123");

		//Click on Submit Button
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("div.next-btn")).click();

		Thread.sleep(2000);
		//Clicking on the HOME Icon
		driver.findElement(By.cssSelector("div.jma-breadcrumb-home")).click();

	}

	@AfterClass(alwaysRun = true)
	public void tearDown() throws Exception {
		driver.quit();
		String verificationErrorString = verificationErrors.toString();
		if (!"".equals(verificationErrorString)) {
			fail(verificationErrorString);
		}
	}

	private boolean isElementPresent(By by) {
		try {
			driver.findElement(by);
			return true;
		} catch (NoSuchElementException e) {
			return false;
		}
	}

	private boolean isAlertPresent() {
		try {
			driver.switchTo().alert();
			return true;
		} catch (NoAlertPresentException e) {
			return false;
		}
	}

	private String closeAlertAndGetItsText() {
		try {
			Alert alert = driver.switchTo().alert();
			String alertText = alert.getText();
			if (acceptNextAlert) {
				alert.accept();
			} else {
				alert.dismiss();
			}
			return alertText;
		} finally {
			acceptNextAlert = true;
		}
	}
}
