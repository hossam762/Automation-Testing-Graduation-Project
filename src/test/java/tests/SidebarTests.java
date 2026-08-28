package tests;
import base.BaseTest;
import io.qameta.allure.Description;
import org.testng.*;
import org.testng.annotations.Test;
import pages.*;
import utils.*;
import java.util.*;
public class SidebarTests extends BaseTest
{
    @Test @Description("Test Case #11: Verify sidebar menu UI")
    public void tc11(){
        loginWithValidCredentials();List<String> expected=List.of("Admin","PIM","Leave","Time","Recruitment","My Info","Performance","Dashboard","Directory");
        Assert.assertTrue(new SidebarPage(DriverManager.getDriver()).containsAll(expected),"The sidebar should contain all required menu items.");
    }
}
