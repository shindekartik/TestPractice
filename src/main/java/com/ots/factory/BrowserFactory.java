package com.ots.factory;

import java.security.PublicKey;
import java.sql.Driver;
import java.time.Duration;

import org.apache.commons.collections4.map.StaticBucketMap;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.ots.dataprovider.ConfigUtility;

public class BrowserFactory 

{
//	getter method is used here to return the driver in all project from this test
	static WebDriver driver=null;
	public static WebDriver getDriver()
	{
		return driver;
	}
	
	public static WebDriver startBrowser(String browser, String appUrl )
	{
//	WebDriver driver=null;

	if(browser.equalsIgnoreCase("Chrome")||browser.equalsIgnoreCase("GC")||browser.equalsIgnoreCase("Google Chrome"))
	{
		ChromeOptions options=new ChromeOptions();
		if(ConfigUtility.readProperty("headless").equalsIgnoreCase("true"))
		{
			options.addArguments("--headless=new");
		}
			driver=new ChromeDriver(options);
	}
	else if (browser.equalsIgnoreCase("Firefox")||browser.equalsIgnoreCase("FF")||browser.equalsIgnoreCase("Mozila Firefox")) 
	{
		driver=new FirefoxDriver();
	}
	else if (browser.equalsIgnoreCase("Edge")||browser.equalsIgnoreCase("MicrosoftEdge")) 
	{
		driver=new EdgeDriver();
	}
	else {
		System.out.println("Currently we only support Chrome, Firefox, edge");
	}
	
	driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
	driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(10));
//	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	String implicitwaitString=ConfigUtility.readProperty("implicitwait");
	int iwait=Integer.parseInt(implicitwaitString);
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(iwait));
	
//	implict can be used as below
//	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Integer.parseInt(ConfigUtility.readProperty("implicitwait"))));
//	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Integer.parseInt(ConfigUtility.readProperty("pageloadtimeout"))));

	
	driver.manage().window().maximize();
	driver.get(appUrl);
	return driver;
	
	
	
	}
}
	
