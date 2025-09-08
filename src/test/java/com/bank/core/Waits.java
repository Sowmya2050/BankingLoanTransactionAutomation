package com.bank.core;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Waits extends WebDriverWait {
  public Waits(WebDriver d) {
    super(d, Duration.ofSeconds(Config.timeout()));
    pollingEvery(Duration.ofMillis(500));
    ignoring(Exception.class);
  }
}
	