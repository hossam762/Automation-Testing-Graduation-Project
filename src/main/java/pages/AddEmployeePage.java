package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AddEmployeePage extends BasePage {

 private final By firstNameInput =
         By.name("firstName");

 private final By lastNameInput =
         By.name("lastName");

 private final By saveButton =
         By.xpath("//button[@type='submit']");

 private final By firstNameRequired =
         By.xpath("//input[@name='firstName']" +
                 "/ancestor::div[contains(@class,'oxd-input-group')]" +
                 "//span[normalize-space()='Required']");

 private final By personalDetailsHeader =
         By.xpath("//h6[normalize-space()='Personal Details']");

 private final By formLoader =
         By.cssSelector(".oxd-form-loader");


 public AddEmployeePage(WebDriver driver) {
  super(driver);
 }


 public boolean areFirstAndLastNameDisplayed() {

  wait.until(
          ExpectedConditions.urlContains("/pim/addEmployee")
  );

  wait.until(
          ExpectedConditions.invisibilityOfElementLocated(
                  formLoader
          )
  );

  boolean firstNameDisplayed =
          wait.until(
                  ExpectedConditions.visibilityOfElementLocated(
                          firstNameInput
                  )
          ).isDisplayed();

  boolean lastNameDisplayed =
          wait.until(
                  ExpectedConditions.visibilityOfElementLocated(
                          lastNameInput
                  )
          ).isDisplayed();

  return firstNameDisplayed && lastNameDisplayed;
 }


 public void saveWithLastNameOnly(String lastName) {

  wait.until(
          ExpectedConditions.invisibilityOfElementLocated(
                  formLoader
          )
  );

  type(lastNameInput, lastName);

  wait.until(
          ExpectedConditions.invisibilityOfElementLocated(
                  formLoader
          )
  );

  click(saveButton);
 }


 public boolean isFirstNameRequiredDisplayed() {

  return isDisplayed(firstNameRequired);
 }


 public void addEmployee(
         String firstName,
         String lastName) {

  wait.until(
          ExpectedConditions.invisibilityOfElementLocated(
                  formLoader
          )
  );

  type(firstNameInput, firstName);

  type(lastNameInput, lastName);

  wait.until(
          ExpectedConditions.invisibilityOfElementLocated(
                  formLoader
          )
  );

  click(saveButton);
 }


 public boolean isPersonalDetailsDisplayed() {

  wait.until(
          ExpectedConditions.urlContains(
                  "/pim/viewPersonalDetails"
          )
  );

  wait.until(
          ExpectedConditions.invisibilityOfElementLocated(
                  formLoader
          )
  );

  return wait.until(
          ExpectedConditions.visibilityOfElementLocated(
                  personalDetailsHeader
          )
  ).isDisplayed();
 }
}