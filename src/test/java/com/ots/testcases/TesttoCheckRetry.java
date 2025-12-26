package com.ots.testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.ots.listeners.RetryAn;

public class TesttoCheckRetry 
{
	@Test(retryAnalyzer = RetryAn.class)
	public void name() 
	{
		System.out.println("Test1");
		System.out.println("Test2");
		Assert.assertTrue(false);
		System.out.println("Test3");
		System.out.println("Test4");
		
	}

}
