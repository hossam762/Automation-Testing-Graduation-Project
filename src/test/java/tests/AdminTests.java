package tests;

import base.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AdminPage;
import utils.DriverManager;

public class AdminTests extends BaseTest {

    @Test
    @Description("Test Case #9: Verify Admin > Add User page")
    public void tc9() {

        loginWithValidCredentials();

        AdminPage adminPage =
                new AdminPage(DriverManager.getDriver());

        openAddUserPage(adminPage);

        Assert.assertTrue(
                adminPage.areRequiredFieldsDisplayed(),
                "The Add User form should contain User Role, " +
                        "Employee Name, Username, and Password fields."
        );
    }


    @Step("Navigate to Admin > User Management > Users and click Add")
    private void openAddUserPage(AdminPage adminPage) {

        adminPage.openAddUserPage();
    }
}