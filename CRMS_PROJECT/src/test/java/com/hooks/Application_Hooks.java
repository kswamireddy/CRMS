package com.hooks;

import java.io.IOException;
import java.util.Properties;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import com.driver_factory.Driver_Factory;
import com.config_reader.Config_Reader;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Application_Hooks {
	private Driver_Factory driverfactory;
	private WebDriver driver;
	private Config_Reader configreader;
	Properties prop;

	@Before(order = 0)
	public void getpropety() throws IOException {
		configreader = new Config_Reader();
		prop = configreader.init_prop();	
	}

	@Before(order = 1)
	public void launchbrowser() {
		String browsername = prop.getProperty("browser");
		driverfactory = new Driver_Factory();
		driver = driverfactory.init_driver(browsername);
	}

	@After(order = 1)
	public void screenshot(Scenario Sc) {
		if (Sc.isFailed()) {
			  String screenshotName= Sc.getName().replaceAll("", "_");
			  byte[] sourcepath = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
			  Sc.attach(sourcepath, "image/png",screenshotName );
		}
		driver.quit();
	}
}
