package com.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.qa.factory.DriverFactory;

import com.qa.util.ElementUtil;

public class CreateAnAccountPage 
{
	private WebDriver driver = DriverFactory.getDriver();
	private ElementUtil eu = new ElementUtil(driver);
	private By createemailID = By.id("email_create");
	private By signInButton = By.id("SubmitCreate");
	private By CreateAnAccountTest= By.xpath("//h3[text()='Create an account']");
	public CreateAnAccountPage(WebDriver driver)
	{
		this.driver=driver;
	}
	public void enterEmail(String email)
	{
		eu.doSendKeys(createemailID, email);
	}
	public void clickCreateAccount()
	{
		eu.doClick(signInButton);
	}
	public boolean CreateAnAccountVisiable()
	{
		return driver.findElement(CreateAnAccountTest).isDisplayed();
	}

}
