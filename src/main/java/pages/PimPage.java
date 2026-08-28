package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class PimPage extends BasePage {

 private final By pimMenu =
         By.xpath("//span[normalize-space()='PIM']");

 private final By employeeListTab =
         By.xpath("//a[normalize-space()='Employee List']");

 private final By addEmployeeTab =
         By.xpath("//a[normalize-space()='Add Employee']");

 private final By employeeNameInput =
         By.xpath("//label[normalize-space()='Employee Name']" +
                 "/ancestor::div[contains(@class,'oxd-input-group')]//input");

 private final By autocompleteOptions =
         By.cssSelector(".oxd-autocomplete-option");

 private final By searchButton =
         By.xpath("//button[normalize-space()='Search']");

 private final By noRecordsFound =
         By.xpath("//*[contains(normalize-space(),'No Records Found')]");

 private final By loadingSpinner =
         By.cssSelector(".oxd-loading-spinner");

 private final By formLoader =
         By.cssSelector(".oxd-form-loader");


 public PimPage(WebDriver driver) {
  super(driver);
 }


 public void openEmployeeList() {

  waitForLoaders();

  click(pimMenu);

  waitForLoaders();

  click(employeeListTab);

  waitForLoaders();
 }


 public void openAddEmployee() {

  waitForLoaders();

  click(pimMenu);

  waitForLoaders();

  click(addEmployeeTab);

  wait.until(
          ExpectedConditions.urlContains("/pim/addEmployee")
  );

  waitForLoaders();
 }


 public void searchExistingEmployee(String name) {

  waitForLoaders();

  type(employeeNameInput, name);

  List<WebElement> options =
          wait.until(
                  ExpectedConditions.visibilityOfAllElementsLocatedBy(
                          autocompleteOptions
                  )
          );

  options.get(0).click();

  waitForLoaders();

  click(searchButton);

  waitForLoaders();
 }


 public void searchNonExistingEmployee(String name) {

  waitForLoaders();

  type(employeeNameInput, name);

  click(searchButton);

  waitForLoaders();
 }


 public boolean resultsContain(String employeeName) {

  waitForLoaders();

  By tableRows =
          By.cssSelector(".oxd-table-body .oxd-table-row");

  List<WebElement> rows =
          wait.until(
                  ExpectedConditions.presenceOfAllElementsLocatedBy(
                          tableRows
                  )
          );

  String[] nameParts =
          employeeName.toLowerCase().trim().split("\\s+");

  for (WebElement row : rows) {

   String rowText =
           row.getText().toLowerCase();

   boolean containsAllParts = true;

   for (String part : nameParts) {

    if (!rowText.contains(part)) {
     containsAllParts = false;
     break;
    }
   }

   if (containsAllParts) {
    return true;
   }
  }

  return false;
 }


 public boolean isNoRecordsFoundDisplayed() {

  return isDisplayed(noRecordsFound);
 }


 private void waitForLoaders() {

  wait.until(
          ExpectedConditions.invisibilityOfElementLocated(
                  loadingSpinner
          )
  );

  wait.until(
          ExpectedConditions.invisibilityOfElementLocated(
                  formLoader
          )
  );
 }
}