package com.ots.listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;
import com.ots.helper.Utility;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.ots.dataprovider.ConfigUtility;
import com.ots.factory.BrowserFactory;

public class MyTestNGListeners implements ITestListener 

{

	public void onTestSuccess(ITestResult result) 
	{
//		System.out.println("LOG:INFO-Test PAssed"+result.getMethod().getMethodName());
//		instead of using above statement tolog we can use listerers
		ChainTestListener.log("LOG:INFO-Test PAssed"+result.getMethod().getMethodName());
	}
	
	public void onTestFailure(ITestResult result) 
	{
//		System.out.println("LOG:INFO-Test Failed"+result.getMethod().getMethodName());
//		System.out.println("LOG:INFO-Exception"+result.getThrowable().getMessage());
		ChainTestListener.log("LOG:INFO-Test Failed"+result.getMethod().getMethodName());
		ChainTestListener.log("LOG:INFO-Exception"+result.getThrowable().getMessage());
		if(ConfigUtility.readProperty("screenshotonfailure").equalsIgnoreCase("true"))
		{
			String base64=Utility.captureScreenshot(BrowserFactory.getDriver(),"base64");
			ChainTestListener.embed(base64, "image/png");
		}
		
	}
	
	public void onTestSkip(ITestResult result) 
	{
		System.out.println("LOG:INFO-Test Skip"+result.getMethod().getMethodName());
		System.out.println("LOG:INFO-Exception"+result.getThrowable().getMessage());
	}
	
}
