package utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropOperations {
	Properties prop;
	
	public PropOperations(String filePath) throws IOException {
		File file = new File(filePath);
		FileInputStream inputStream = new FileInputStream(file);
		
		prop = new Properties();
		prop.load(inputStream);
	}
	
	public String getValue(String key) throws IOException {
		return prop.getProperty(key);
	}
	
	public static void main(String[] args) throws IOException {
		PropOperations propOperations = new PropOperations(".//src/test/resources/config.properties");
		String value = propOperations.getValue("url");
		System.out.println(value);
		
		String email = propOperations.getValue("password");
		System.out.println(email);
		
		System.out.println(propOperations.getValue("browser"));
		
		
	}
	
}
