package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class DashboardPage extends BasePage {

    private final By dashboardHeader =
            By.xpath("//h6[normalize-space()='Dashboard']");


    public DashboardPage(WebDriver driver) {
        super(driver);
    }


    public boolean isDashboardUrlCorrect() {

        try {

            wait.until(
                    ExpectedConditions.urlContains("/dashboard/index")
            );

            return true;

        } catch (TimeoutException e) {

            return false;
        }
    }


    public boolean isDashboardDisplayed() {

        return isDisplayed(dashboardHeader);
    }
}