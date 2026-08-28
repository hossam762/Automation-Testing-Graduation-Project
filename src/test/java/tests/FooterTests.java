package tests;

import base.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.FooterPage;
import utils.DriverManager;

public class FooterTests extends BaseTest {

    @Test
    @Description("Test Case #10: Verify the OrangeHRM footer/branding link")
    public void tc10() {

        loginWithValidCredentials();

        FooterPage footerPage =
                new FooterPage(DriverManager.getDriver());

        Assert.assertTrue(
                footerPage.getFooterText().contains("OrangeHRM, Inc"),
                "The footer text should contain OrangeHRM, Inc."
        );

        String newTabUrl =
                openBrandingLink(footerPage);

        Assert.assertTrue(
                newTabUrl.contains("orangehrm.com"),
                "The new tab URL should contain orangehrm.com."
        );
    }


    @Step("Click the OrangeHRM branding link and switch to the new tab")
    private String openBrandingLink(FooterPage footerPage) {

        return footerPage.openBrandingLinkAndGetUrl();
    }
}