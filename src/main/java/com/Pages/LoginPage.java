package com.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.qa.util.ElementUtil;

public class LoginPage 
{
	private WebDriver driver;
	private By emailID = By.id("email");
	private By password = By.id("passwd");
	private By signInButton = By.id("SubmitLogin");
	private ElementUtil eu = new ElementUtil(driver);
	private By forgotPasswordLink = By.linkText("Forgot your password?");
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
	}
	public String getLoginpageTitle()
	{
		return driver.getTitle();
	}
	public boolean isForgotPasswordLinkExists()
	{
		return driver.findElement(forgotPasswordLink).isDisplayed();
	}
	public void enterUserName(String username)
	{
		//driver.findElement(By.id("")).sendKeys("test");
		driver.findElement(emailID).sendKeys(username);
	}
	public void enterPassword(String pwd)
	{
		driver.findElement(password).sendKeys(pwd);
	}
	public void clickOnLogin()
	{
		driver.findElement(signInButton).click();
		//eu.doClick(signInButton);
	}
}
