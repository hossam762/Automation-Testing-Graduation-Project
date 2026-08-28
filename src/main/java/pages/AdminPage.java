package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AdminPage extends BasePage {

 private final By adminMenu =
         By.xpath("//span[normalize-space()='Admin']");

 private final By addButton =
         By.xpath("//button[normalize-space()='Add']");

 private final By userRoleField =
         By.xpath("//label[normalize-space()='User Role']");

 private final By employeeNameField =
         By.xpath("//label[normalize-space()='Employee Name']");

 private final By usernameField =
         By.xpath("//label[normalize-space()='Username']");

 private final By passwordField =
         By.xpath("//label[normalize-space()='Password']");


 public AdminPage(WebDriver driver) {
  super(driver);
 }


 public void openAddUserPage() {

  click(adminMenu);

  click(addButton);
 }


 public boolean areRequiredFieldsDisplayed() {

  return isDisplayed(userRoleField)
          && isDisplayed(employeeNameField)
          && isDisplayed(usernameField)
          && isDisplayed(passwordField);
 }
}