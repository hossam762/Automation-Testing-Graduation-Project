package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class FooterPage extends BasePage {

 private final By footer =
         By.className("oxd-layout-footer");

 private final By brandingLink =
         By.xpath("//a[contains(normalize-space(),'OrangeHRM, Inc')]");

 public FooterPage(WebDriver driver) {
  super(driver);
 }

 public String getFooterText() {
  WebElement footerElement = visible(footer);

  ((JavascriptExecutor) driver)
          .executeScript("arguments[0].scrollIntoView(true);", footerElement);

  return footerElement.getText();
 }

 public String openBrandingLinkAndGetUrl() {

  String originalWindow = driver.getWindowHandle();

  WebElement link = wait.until(
          ExpectedConditions.elementToBeClickable(brandingLink)
  );

  ((JavascriptExecutor) driver)
          .executeScript("arguments[0].scrollIntoView(true);", link);

  link.click();

  wait.until(driver -> driver.getWindowHandles().size() > 1);

  for (String window : driver.getWindowHandles()) {
   if (!window.equals(originalWindow)) {
    driver.switchTo().window(window);
    break;
   }
  }

  wait.until(ExpectedConditions.urlContains("orangehrm.com"));

  return driver.getCurrentUrl();
 }
}