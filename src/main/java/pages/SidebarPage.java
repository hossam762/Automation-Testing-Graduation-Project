package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;

public class SidebarPage extends BasePage {

    private final By menuItems =
            By.cssSelector("aside .oxd-main-menu-item span");


    public SidebarPage(WebDriver driver) {
        super(driver);
    }


    public boolean containsAll(List<String> expectedItems) {

        List<String> actualItems =
                driver.findElements(menuItems)
                        .stream()
                        .map(element -> element.getText().trim())
                        .toList();

        return actualItems.containsAll(expectedItems);
    }
}