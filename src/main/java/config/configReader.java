package config;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class configReader {
	
	private static Properties prop;
	static {
	    try {
	        prop = new Properties();
	        FileInputStream ip = new FileInputStream(
	                System.getProperty("user.dir") +
	                "C:\\Users\\indra\\eclipse-workspace\\irctc\\src\\main\\java\\resources\\config.properties"
	        );
	        prop.load(ip);
	    } catch (IOException e) {
	        e.printStackTrace();
	    }
	}
	 	
	 public static String getFile(String key) {
		 return prop.getProperty(key);
	 }
	 
}
