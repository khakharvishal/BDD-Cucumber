package com.qa.util;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.qa.factory.DriverFactory;
import org.openqa.selenium.WebElement;

public class ElementUtil {
    private WebDriver driver= DriverFactory.getDriver();
	
	public ElementUtil(WebDriver driver)
	{
		this.driver = driver;
	}
	public WebElement getElement(By locator)
	{
		return driver.findElement(locator);
	}
	public void doSendKeys(By locator, String value)
	{
		getElement(locator).sendKeys(value);
	}
	public void doClick(By locator)
	{
		getElement(locator).click();
	}
	
}
