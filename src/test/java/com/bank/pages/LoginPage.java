package com.bank.pages;

import com.bank.core.Waits;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage {
  private final WebDriver driver; private final Waits waits;
  private final By loginPanel = By.id("loginPanel");
  private final By username = By.name("username");
  private final By password = By.name("password");
  private final By loginBtn = By.cssSelector("input[type='submit'][value='Log In']");

  public LoginPage(WebDriver driver, Waits waits){ this.driver=driver; this.waits=waits; }

  public void login(String user, String pass){
    waits.until(ExpectedConditions.visibilityOfElementLocated(loginPanel));
    driver.findElement(username).clear();
    driver.findElement(username).sendKeys(user);
    driver.findElement(password).clear();
    driver.findElement(password).sendKeys(pass);
    driver.findElement(loginBtn).click();
  }

  public boolean isLoggedIn() {
	  boolean hasAccountsLink =
	      !driver.findElements(By.linkText("Accounts Overview")).isEmpty();
	  boolean hasWelcome = driver.getPageSource().toLowerCase().contains("welcome");
	  return hasAccountsLink || hasWelcome;
	}

}
