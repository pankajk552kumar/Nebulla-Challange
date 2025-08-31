package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyOperations {
	public static Properties properties;

	/*
	 * This method is for reading the data from property file
	 */
	public static String getPropertyValueByKey(String key) throws IOException {
		properties = new Properties();
		FileInputStream fis = new FileInputStream("src/main/resources/configfile/config.properties");
		properties.load(fis);
		return properties.getProperty(key);
	}

}
