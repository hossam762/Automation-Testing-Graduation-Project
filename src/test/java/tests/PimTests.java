package tests;

import base.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AddEmployeePage;
import pages.PimPage;
import utils.DriverManager;
import utils.JsonDataProvider;

public class PimTests extends BaseTest {

 @Test(
         dataProvider = "employeeData",
         dataProviderClass = JsonDataProvider.class
 )
 @Description("Test Case #4: Search for an employee")
 public void tc4(
         String knownEmployee,
         String newEmployeeFirstName,
         String newEmployeeLastName,
         String invalidEmployee) {

  loginWithValidCredentials();

  PimPage pimPage =
          new PimPage(DriverManager.getDriver());

  openEmployeeList(pimPage);

  searchExistingEmployee(
          pimPage,
          knownEmployee
  );

  Assert.assertTrue(
          pimPage.resultsContain(knownEmployee),
          "The results table should contain the searched employee."
  );
 }


 @Test(
         dataProvider = "employeeData",
         dataProviderClass = JsonDataProvider.class
 )
 @Description("Test Case #5: Search for a non-existing employee")
 public void tc5(
         String knownEmployee,
         String newEmployeeFirstName,
         String newEmployeeLastName,
         String invalidEmployee) {

  loginWithValidCredentials();

  PimPage pimPage =
          new PimPage(DriverManager.getDriver());

  openEmployeeList(pimPage);

  searchNonExistingEmployee(
          pimPage,
          invalidEmployee
  );

  Assert.assertTrue(
          pimPage.isNoRecordsFoundDisplayed(),
          "The No Records Found message should be displayed."
  );
 }


 @Test
 @Description("Test Case #6: Open Add Employee page")
 public void tc6() {

  loginWithValidCredentials();

  PimPage pimPage =
          new PimPage(DriverManager.getDriver());

  openAddEmployee(pimPage);

  Assert.assertTrue(
          DriverManager.getDriver()
                  .getCurrentUrl()
                  .contains("/pim/addEmployee"),
          "The URL should contain /pim/addEmployee."
  );

  AddEmployeePage addEmployeePage =
          new AddEmployeePage(
                  DriverManager.getDriver()
          );

  Assert.assertTrue(
          addEmployeePage.areFirstAndLastNameDisplayed(),
          "First Name and Last Name fields should be displayed."
  );
 }


 @Test(
         dataProvider = "employeeData",
         dataProviderClass = JsonDataProvider.class
 )
 @Description("Test Case #7: Add a new employee with an empty required field")
 public void tc7(
         String knownEmployee,
         String newEmployeeFirstName,
         String newEmployeeLastName,
         String invalidEmployee) {

  loginWithValidCredentials();

  PimPage pimPage =
          new PimPage(DriverManager.getDriver());

  openAddEmployee(pimPage);

  AddEmployeePage addEmployeePage =
          new AddEmployeePage(
                  DriverManager.getDriver()
          );

  saveWithLastNameOnly(
          addEmployeePage,
          newEmployeeLastName
  );

  Assert.assertTrue(
          addEmployeePage.isFirstNameRequiredDisplayed(),
          "Required should be displayed under First Name."
  );
 }


 @Test(
         dataProvider = "employeeData",
         dataProviderClass = JsonDataProvider.class
 )
 @Description("Test Case #8: End-to-end add a new employee successfully")
 public void tc8(
         String knownEmployee,
         String newEmployeeFirstName,
         String newEmployeeLastName,
         String invalidEmployee) {

  loginWithValidCredentials();

  String uniqueFirstName =
          newEmployeeFirstName + System.currentTimeMillis();

  PimPage pimPage =
          new PimPage(DriverManager.getDriver());

  openAddEmployee(pimPage);

  AddEmployeePage addEmployeePage =
          new AddEmployeePage(
                  DriverManager.getDriver()
          );

  addEmployee(
          addEmployeePage,
          uniqueFirstName,
          newEmployeeLastName
  );

  Assert.assertTrue(
          addEmployeePage.isPersonalDetailsDisplayed(),
          "The Personal Details page should open for the new employee."
  );

  openEmployeeList(pimPage);

  String fullEmployeeName =
          uniqueFirstName + " " + newEmployeeLastName;

  searchExistingEmployee(
          pimPage,
          fullEmployeeName
  );

  Assert.assertTrue(
          pimPage.resultsContain(uniqueFirstName),
          "The newly created employee should appear in the results."
  );
 }


 @Step("Navigate to PIM > Employee List")
 private void openEmployeeList(PimPage pimPage) {

  pimPage.openEmployeeList();
 }


 @Step("Search for existing employee: {employeeName}")
 private void searchExistingEmployee(
         PimPage pimPage,
         String employeeName) {

  pimPage.searchExistingEmployee(employeeName);
 }


 @Step("Search for non-existing employee: {employeeName}")
 private void searchNonExistingEmployee(
         PimPage pimPage,
         String employeeName) {

  pimPage.searchNonExistingEmployee(employeeName);
 }


 @Step("Navigate to PIM > Add Employee")
 private void openAddEmployee(PimPage pimPage) {

  pimPage.openAddEmployee();
 }


 @Step("Enter Last Name only and click Save")
 private void saveWithLastNameOnly(
         AddEmployeePage addEmployeePage,
         String lastName) {

  addEmployeePage.saveWithLastNameOnly(lastName);
 }


 @Step("Enter valid First Name and Last Name, then click Save")
 private void addEmployee(
         AddEmployeePage addEmployeePage,
         String firstName,
         String lastName) {

  addEmployeePage.addEmployee(
          firstName,
          lastName
  );
 }
}