package com.demoqa.framework.base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import com.demoqa.framework.driver.DriverFactory;
import com.demoqa.framework.utils.ConfigManager;

public class BaseTest {

	protected WebDriver driver;

	@BeforeMethod
	public void setup() {
		driver = DriverFactory.getDriver();
		driver.get(ConfigManager.getProperty("baseUrl"));
	}

	@AfterMethod
	public void tearDown() {
		DriverFactory.quitDriver();
	}
}
