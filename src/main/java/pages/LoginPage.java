package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.ConfigReader;

public class LoginPage extends BasePage {

 private final By usernameInput =
         By.name("username");

 private final By passwordInput =
         By.name("password");

 private final By loginButton =
         By.cssSelector("button[type='submit']");

 private final By invalidCredentialsMessage =
         By.cssSelector(".oxd-alert-content-text");

 private final By requiredMessages =
         By.xpath("//span[contains(@class,'oxd-input-field-error-message') " +
                 "and normalize-space()='Required']");


 public LoginPage(WebDriver driver) {
  super(driver);
 }


 public void open() {

  driver.get(
          ConfigReader.get("base.url") + "auth/login"
  );
 }


 public void login(String username, String password) {

  type(usernameInput, username);

  type(passwordInput, password);

  click(loginButton);
 }


 public void clickLoginWithoutData() {

  click(loginButton);
 }


 public String getInvalidCredentialsMessage() {

  return visible(invalidCredentialsMessage).getText();
 }


 public int getRequiredMessageCount() {

  wait.until(
          ExpectedConditions.numberOfElementsToBe(
                  requiredMessages,
                  2
          )
  );

  return driver.findElements(requiredMessages).size();
 }
}