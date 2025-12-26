package com.ots.testcases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.ots.base.BaseClass;
import com.ots.dataprovider.DataProviders;
import com.ots.dataprovider.ExcelUtility;
import com.ots.pages.DashboardPage;
import com.ots.pages.LoginPage;

public class LoginTest extends BaseClass

{
	@Test(description = "This test will check valid user login functionality", dataProvider = "logindata", dataProviderClass = DataProviders.class)
	public void validLogin(String usernam, String pass) 
	{
	
		LoginPage loginPage=new LoginPage(driver);
		DashboardPage dashboardPage=	loginPage.loginToApplication(usernam, pass);
		String welcomeString=dashboardPage.getwelcomemessagetext();
		Assert.assertTrue(welcomeString.contains("Welcome"),"Login message didnot appear");
		dashboardPage.signoutapplication();
		
		Assert.assertTrue(loginPage.isHeaderPresent(),"Logout Failed - Sign In Is Not Present");
	}
	
	
	
}
