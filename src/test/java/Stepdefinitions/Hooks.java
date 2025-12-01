package Stepdefinitions;

import org.openqa.selenium.WebDriver;

import utils.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
	@Before
	public void start() {
		WebDriver driver=DriverManager.getDriver();
		driver.get("https://parabank.parasoft.com/parabank/index.htm");
	}

	@After
	public void TearDown() {
		DriverManager.quitDriver();
}
}
