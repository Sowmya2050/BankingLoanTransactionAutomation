package com.bank.pages;
	
import com.bank.core.Waits;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class RequestLoanPage {
  private final WebDriver driver;
  private final Waits waits;

  private final By amount      = By.id("amount");
  private final By downPayment = By.id("downPayment");
  private final By fromAccount = By.id("fromAccountId");

  // broad submit/button locator; we will filter by label
  private final By anySubmit = By.cssSelector(
      "input[type='submit'], button[type='submit'], input.button, button");

  // result page locators (specific)
  private final By decisionHeader = By.xpath(
      "//*[contains(normalize-space(.),'Loan Request Processed') and " +
      "(self::h1 or self::h2 or contains(@class,'title'))]"
  );
  private final By statusValue = By.xpath(
      "//td[normalize-space(.)='Status:']/following-sibling::td[1]"
  );

  public RequestLoanPage(WebDriver driver, Waits waits) {
    this.driver = driver;
    this.waits  = waits;
  }

  public void openFromLeftNav() {
    driver.findElement(By.linkText("Request Loan")).click();
    waits.until(ExpectedConditions.visibilityOfElementLocated(amount));
  }

  public void request(String amt, String down) {
    driver.findElement(amount).clear();
    driver.findElement(amount).sendKeys(amt);

    driver.findElement(downPayment).clear();
    driver.findElement(downPayment).sendKeys(down);

    new Select(driver.findElement(fromAccount)).selectByIndex(0);

    WebElement apply = findApplyButton();
    ((JavascriptExecutor)driver).executeScript(
        "arguments[0].scrollIntoView({block:'center'});", apply);
    try {
      apply.click();
    } catch (WebDriverException e) {
      ((JavascriptExecutor)driver).executeScript("arguments[0].click();", apply);
    }

    // >>> Wait for the real result page (header OR Status cell)
    waits.until(ExpectedConditions.or(
        ExpectedConditions.visibilityOfElementLocated(statusValue),
        ExpectedConditions.visibilityOfElementLocated(decisionHeader)
    ));
  }

  public boolean decisionShown() {
    return !driver.findElements(statusValue).isEmpty()
        || !driver.findElements(decisionHeader).isEmpty();
  }

  public String decisionText() {
    List<WebElement> st = driver.findElements(statusValue);
    if (!st.isEmpty()) return st.get(0).getText().trim(); // “Approved” / “Denied”
    List<WebElement> hd = driver.findElements(decisionHeader);
    return hd.isEmpty() ? "" : hd.get(0).getText().trim();
  }

  // ---- helpers ----
  private WebElement findApplyButton() {
    return waits.until(d -> {
      for (WebElement el : d.findElements(anySubmit)) {
        if (!el.isDisplayed() || !el.isEnabled()) continue;
        String label = el.getTagName().equalsIgnoreCase("input")
            ? el.getAttribute("value")
            : el.getText();
        if (label != null && label.toLowerCase().contains("apply")) return el;
      }
      return null;
    });
  }
}

