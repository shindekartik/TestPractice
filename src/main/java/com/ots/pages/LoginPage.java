package com.ots.pages;

import java.security.PrivateKey;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class LoginPage 
{
   WebDriver driver;
   
   //   this driver will come from main test
   public LoginPage(WebDriver driver) 
   {
	this.driver=driver;
   }
	
	private By username=By.id("email1");
	private By password=By.name("password1");
	private By signin=By.xpath("//button[text()='Sign in']");
	private By signup=By.xpath("//a[text()='New user? Signup']");
	private By header=By.xpath("//h2[text()='Sign In']");
	
	public DashboardPage loginToApplication(String name, String pass) 
	
	{
		driver.findElement(username).sendKeys(name);
		driver.findElement(password).sendKeys(pass);
		driver.findElement(signin).click();
		
		DashboardPage dashboard= PageFactory.initElements(driver, DashboardPage.class);
		return dashboard;
	}
	
	public RegistrationPage registeruser() 
	{
		driver.findElement(signup).click();
		
		RegistrationPage userRegistrationPage=new RegistrationPage(driver);
		return userRegistrationPage;
	}
	
	public boolean isHeaderPresent() 
	{
	boolean status=	driver.findElement(header).isDisplayed();
		return status;
	}
	
}
