package com.ots.listeners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

import com.ots.dataprovider.ConfigUtility;

public class RetryAn implements IRetryAnalyzer
{
	private int retryCount=0;
	private int maxRetryCount= Integer.parseInt(ConfigUtility.readProperty("Retry"));
	
	public boolean retry(ITestResult result) 
	{
		if(retryCount<maxRetryCount)
		{
			retryCount++;
			return true;
			
		}
		return false;
		
	}

}
