package com.bank.core;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
  protected WebDriver driver;
  protected Waits waits;

  @BeforeMethod
  public void openBrowser() {
    driver = DriverFactory.create();
    driver.manage().window().maximize();
    driver.get(Config.get("baseUrl"));
    waits = new Waits(driver);
  }

  @AfterMethod(alwaysRun = true)
  public void closeBrowser() { DriverFactory.quit(); }
}

