package utils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
public final class DriverManager {
 private static final ThreadLocal<WebDriver> DRIVER=new ThreadLocal<>();
 private DriverManager(){}
 public static void createDriver(){ String browser=ConfigReader.get("browser").toLowerCase(); WebDriver driver=switch(browser){case "chrome"->new ChromeDriver(); case "edge"->new EdgeDriver(); default->throw new IllegalArgumentException("Unsupported browser: "+browser);}; driver.manage().window().maximize(); DRIVER.set(driver);}
 public static WebDriver getDriver(){return DRIVER.get();}
 public static void quitDriver(){WebDriver d=DRIVER.get(); if(d!=null){d.quit(); DRIVER.remove();}}
}
