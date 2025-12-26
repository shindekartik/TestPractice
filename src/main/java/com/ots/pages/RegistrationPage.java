package com.ots.pages;

import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class RegistrationPage 

{
    WebDriver driver;
	
	public RegistrationPage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	
	private By alreadyUser=By.xpath("//a[normalize-space()='Already a user? Login']");
	
	private By nameField=By.name("name");
	
	private By emailField=By.name("email");
	
	private By passwordField=By.id("password");
	
	private By interest=By.xpath("//label[normalize-space()='Java']");
	
	private By gender=By.xpath("//input[@value='Male']");
	
	private By state=By.id("state");
	
	private By hobbies=By.id("hobbies");
	
	private By signUpButton=By.xpath("//button[normalize-space()='Sign up']");
	
	
	public LoginPage alreadyRegistered()
	{
		driver.findElement(alreadyUser).click();
		
		LoginPage login=new LoginPage(driver);
		
		return login;
	}
	
	
	public void enterUserName(String username)
	{
		driver.findElement(nameField).sendKeys(username);
	}
	
	public void enterEmail(String email)
	{
		driver.findElement(emailField).sendKeys(email);
	}
	
	public void enterPassword(String pass)
	{
		driver.findElement(passwordField).sendKeys(pass);
	}
	
	public void selectInterest()
	{
		driver.findElement(interest).click();
	}
	
	public void selectGenter()
	{
		driver.findElement(gender).click();
	}
	
	public void selectState(String value)
	{
		Select dropdown=new Select(driver.findElement(state));
		
		dropdown.selectByVisibleText(value);
	}
	
	public void selectHobbies(String value)
	{
		Select dropdown=new Select(driver.findElement(hobbies));
		dropdown.selectByVisibleText(value);
	}
	
	public void clickSignUp()
	{
		driver.findElement(signUpButton).click();
//		return null;
	}
	
	
	public void registerNewUser(String username,String emailField,String passoword,String stateValue,String hobbiesValues)
	{
		
		
	}

}
