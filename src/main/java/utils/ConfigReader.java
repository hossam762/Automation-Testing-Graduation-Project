package utils;
import java.io.InputStream;
import java.util.Properties;
public final class ConfigReader {
 private static final Properties P=new Properties();
 static { try(InputStream in=ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")){ if(in==null) throw new RuntimeException("config.properties was not found."); P.load(in);} catch(Exception e){throw new RuntimeException("Failed to load config.properties.",e);} }
 private ConfigReader(){}
 public static String get(String key){return P.getProperty(key);}
 public static int getInt(String key){return Integer.parseInt(get(key));}
}
