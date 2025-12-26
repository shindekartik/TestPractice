package com.ots.pages;

import java.sql.Driver;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DashboardPage 

{

	WebDriver driver;
	
	public DashboardPage(WebDriver driver) 
	{
	this.driver=driver;	
	}
	
	private By welcomeMsg=By.className("welcomeMessage");
	private By sideMenu=By.xpath("//img[@alt='menu']");
	private By logout=By.xpath("//button[normalize-space()='Sign out']");
	
	public String getwelcomemessagetext()
	{
	String welcometextString=driver.findElement(welcomeMsg).getText();
	return welcometextString;
	}
	
	public void signoutapplication() 
	{
		driver.findElement(sideMenu).click();
		driver.findElement(logout).click();
		
	}


	
	
}
