package tests;

import base.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;
import utils.DriverManager;
import utils.JsonDataProvider;

public class LoginTests extends BaseTest {

 @Test(
         dataProvider = "validLogin",
         dataProviderClass = JsonDataProvider.class
 )
 @Description("Test Case #1: Login with valid credentials")
 public void loginWithValidCredentialsTest(
         String username,
         String password) {

  LoginPage loginPage =
          new LoginPage(DriverManager.getDriver());

  openLoginPage(loginPage);

  login(
          loginPage,
          username,
          password
  );

  DashboardPage dashboardPage =
          new DashboardPage(DriverManager.getDriver());

  Assert.assertTrue(
          dashboardPage.isDashboardUrlCorrect(),
          "The URL should contain /dashboard/index."
  );

  Assert.assertTrue(
          dashboardPage.isDashboardDisplayed(),
          "The Dashboard header should be displayed."
  );
 }


 @Test(
         dataProvider = "invalidLogin",
         dataProviderClass = JsonDataProvider.class
 )
 @Description("Test Case #2: Login with invalid credentials")
 public void loginWithInvalidCredentials(
         String username,
         String password) {

  LoginPage loginPage =
          new LoginPage(DriverManager.getDriver());

  openLoginPage(loginPage);

  login(
          loginPage,
          username,
          password
  );

  Assert.assertEquals(
          loginPage.getInvalidCredentialsMessage(),
          "Invalid credentials",
          "The invalid credentials message should be displayed."
  );
 }


 @Test
 @Description("Test Case #3: Login with empty fields")
 public void loginWithEmptyFields() {

  LoginPage loginPage =
          new LoginPage(DriverManager.getDriver());

  openLoginPage(loginPage);

  clickLoginWithoutData(loginPage);

  Assert.assertEquals(
          loginPage.getRequiredMessageCount(),
          2,
          "A Required validation message should appear under both fields."
  );
 }


 @Step("Open the login page")
 private void openLoginPage(LoginPage loginPage) {

  loginPage.open();
 }


 @Step("Enter username and password, then click Login")
 private void login(
         LoginPage loginPage,
         String username,
         String password) {

  loginPage.login(
          username,
          password
  );
 }


 @Step("Click Login while username and password are empty")
 private void clickLoginWithoutData(LoginPage loginPage) {

  loginPage.clickLoginWithoutData();
 }
}