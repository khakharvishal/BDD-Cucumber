package AppHooks;

import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.SkipException;

import com.qa.factory.DriverFactory;
import com.qa.util.ConfigReader;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class ApplicationHooks 
{
	private DriverFactory driverFactory;
	private WebDriver driver;
	private ConfigReader configReader;
	Properties prop;
	
//	@Before(order=0)
//	public void getProperty()
//	{
//		configReader = new ConfigReader();
//		prop = configReader.init_prop();
//	}
//	@Before(order=1)
//	public void launchBrowser()
//	{
//		//String browserName = prop.getProperty("browser");
//		driver = driverFactory.initDriver();
//	}
//	@After(order=0)
//	public void quitBrowser()
//	{
//		driver.quit();
//	}
	@Before(order=0)
	public void skip_scenario(Scenario sc)
	{
		if(sc.getSourceTagNames().contains("@Regression"))
		{
		 throw new SkipException("Skipping this scenario as it is tagged @SkipExecution");
		}
	}
	@Before (order=1)
	public void launchBrowser() {
	    WebDriver driver = new ChromeDriver();
	    DriverFactory.setDriver(driver);
	}

	@After
	public void tearDown() {
	    DriverFactory.quitDriver();
	}
}
