package utils;
import org.testng.annotations.DataProvider;
import java.util.Map;
public class JsonDataProvider {
 @DataProvider(name="validLogin") public static Object[][] validLogin(){Map<String,String>d=TestDataReader.first("validLogin");return new Object[][]{{d.get("username"),d.get("password")}};}
 @DataProvider(name="invalidLogin") public static Object[][] invalidLogin(){Map<String,String>d=TestDataReader.first("invalidLogin");return new Object[][]{{d.get("username"),d.get("password")}};}
 @DataProvider(name="employeeData") public static Object[][] employeeData(){Map<String,String>d=TestDataReader.first("employeeData");return new Object[][]{{d.get("knownEmployee"),d.get("newEmployeeFirstName"),d.get("newEmployeeLastName"),d.get("invalidEmployee")}};}
}
