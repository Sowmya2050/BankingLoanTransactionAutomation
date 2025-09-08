package com.bank.tests;

import com.bank.core.*;
import com.bank.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoanTest extends BaseTest {
  @Test
  public void userCanRequestLoan() {
    LoginPage login = new LoginPage(driver, waits);
    login.login(Config.get("username"), Config.get("password"));
    Assert.assertTrue(login.isLoggedIn(), "Login failed");

    RequestLoanPage loan = new RequestLoanPage(driver, waits);
    loan.openFromLeftNav();
    loan.request("1000", "200");
    Assert.assertTrue(loan.decisionShown(), "Loan decision not shown");
    String status = loan.decisionText();
    Assert.assertFalse(status.isEmpty(), "Status text is empty");
    System.out.println("Loan Status: " + status);

  }
}
