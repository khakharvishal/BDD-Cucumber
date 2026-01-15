package com.qa.factory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class DriverFactory 
{
//	public WebDriver driver;
//	public static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();
//	public WebDriver init_driver(String browser)
//	{
//		if(browser.equals("chrome"))
//		{
//			tlDriver.set(new ChromeDriver());
//		}
//		else if(browser.equals("firefox"))
//		{
//			tlDriver.set(new FirefoxDriver());
//		}
//		else if(browser.equals("safari"))
//		{
//			tlDriver.set(new SafariDriver());
//		}
//		else
//		{
//			System.out.println("Give correct browser name");
//		}
//		getDriver().manage().deleteAllCookies();
//		getDriver().manage().window().maximize();
//		return getDriver();
//		
//	}
//	
//	public static WebDriver getDriver()
//	{
//		return tlDriver.get();
//	}
//	 private static WebDriver driver;
//	 	
//	    public static WebDriver initDriver() {
//	        driver = new ChromeDriver();
//	        return driver;
//	    }
//
//	    public static WebDriver getDriver() {
//	        return driver;
//	    }
	 private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

	    public static WebDriver getDriver() {
	        return driver.get();
	    }

	    public static void setDriver(WebDriver drv) {
	        driver.set(drv);
	    }

	    public static void quitDriver() {
	        driver.get().quit();
	        driver.remove();
	    }
	

}
