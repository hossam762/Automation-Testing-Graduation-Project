package utils;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.InputStream;
import java.util.*;
public final class TestDataReader {
 private static final Map<String,List<Map<String,String>>> DATA=load(); private TestDataReader(){}
 private static Map<String,List<Map<String,String>>> load(){try(InputStream in=TestDataReader.class.getClassLoader().getResourceAsStream("testdata/testdata.json")){if(in==null)throw new RuntimeException("testdata.json was not found.");return new ObjectMapper().readValue(in,new TypeReference<Map<String,List<Map<String,String>>>>(){});}catch(Exception e){throw new RuntimeException("Failed to read testdata.json.",e);}}
 public static Map<String,String> first(String section){return DATA.get(section).get(0);}
}
