package com.bank.core;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverFactory {
  private static final ThreadLocal<WebDriver> TL = new ThreadLocal<>();
  public static WebDriver get(){ return TL.get(); }

  public static WebDriver create() {
    WebDriverManager.chromedriver().setup();
    ChromeOptions opts = new ChromeOptions();
    if (Config.headless()) opts.addArguments("--headless=new");
    TL.set(new ChromeDriver(opts));
    return TL.get();
  }
  public static void quit() {
    WebDriver d = TL.get();
    if (d != null) { d.quit(); TL.remove(); }
  }
}
