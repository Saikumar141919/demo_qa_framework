package com.demoqa.framework.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigManager {

	// Creates a single Properties object to hold all key/value pairs from
	// config.properties.
	// Declared static so it’s shared across the whole class (no need to create
	// multiple instances).
	private static Properties properties = new Properties();

	/*
	 * This block runs once when the class is loaded. FileInputStream opens the
	 * config.properties file. properties.load(fis) reads all key=value pairs into
	 * memory. If the file is missing or unreadable, it prints the error stack
	 * trace.
	 */
	static {
		try {
			FileInputStream fis = new FileInputStream("src/main/resources/config.properties");
			properties.load(fis);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	/*
	 * Checks system property first: If you run with mvn test -Dbrowser=firefox,
	 * Java sets a system property browser=firefox. → This takes priority over the
	 * config file. Fallback to config file: If no system property is found, it
	 * returns the value from config.properties.
	 */
	public static String getProperty(String key) {
		String systemValue = System.getProperty(key);
		if (systemValue != null) {
			return systemValue;
		}
		return properties.getProperty(key);
	}
}
