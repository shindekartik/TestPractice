package com.ots.dataprovider;

import org.testng.annotations.DataProvider;

public class DataProviders 
{
	
	@DataProvider(name="logindata")
	public static Object[][] getLoginData() 
	{
		System.out.println("LOG INFO: Loading data from DP");
     Object [][] arr=ExcelUtility.getData("LoginDetails");
     System.out.println("LOG INFO:  data from DP is ready");
     return arr;
	}
	

}
