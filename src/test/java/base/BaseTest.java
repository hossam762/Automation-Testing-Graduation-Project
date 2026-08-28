package base;

import io.qameta.allure.Step;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.DashboardPage;
import pages.LoginPage;
import utils.DriverManager;
import utils.TestDataReader;

import java.util.Map;

public class BaseTest {

 @BeforeMethod(alwaysRun = true)
 public void setUp() {

  DriverManager.createDriver();
 }


 @AfterMethod(alwaysRun = true)
 public void tearDown() {

  DriverManager.quitDriver();
 }


 @Step("Log in with valid credentials")
 protected void loginWithValidCredentials() {

  Map<String, String> validLogin =
          TestDataReader.first("validLogin");

  LoginPage loginPage =
          new LoginPage(DriverManager.getDriver());

  loginPage.open();

  loginPage.login(
          validLogin.get("username"),
          validLogin.get("password")
  );

  DashboardPage dashboardPage =
          new DashboardPage(DriverManager.getDriver());

  Assert.assertTrue(
          dashboardPage.isDashboardDisplayed(),
          "Dashboard should be displayed after valid login."
  );
 }
}