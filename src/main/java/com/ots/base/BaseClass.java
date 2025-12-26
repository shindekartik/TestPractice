package com.ots.base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.ots.dataprovider.ConfigUtility;
import com.ots.factory.BrowserFactory;

public class BaseClass 

{
	public WebDriver driver;   //if you dont keep this public then we can only access this in current package
	
	@BeforeClass
	public void setup() 
	{
		System.out.println("LOG:INFO-Running before class");
		
		//below code need to use directly when we dont have driver method in browser factory
		/*driver=new ChromeDriver();
		driver.get(ConfigUtility.readProperty("qaenv")+"/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		*/
		
		//once you have browser factory and driver then we cal call that 
		
		String browserName=ConfigUtility.readProperty("browser");
		String appURL=ConfigUtility.readProperty("qaenv");
		
		driver=BrowserFactory.startBrowser(browserName, appURL+"/login");
		
		System.out.println("LOG:INFO-Browser is up & Running");
	}
	
	@AfterClass
	public void teardown()
	{
		System.out.println("LOG:INFO running after class");
		driver.quit();
		System.out.println("LOG:INFO session closed");
		
	}
	
	
}
