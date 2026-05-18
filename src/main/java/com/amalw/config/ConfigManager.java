package com.amalw.config;

import java.io.InputStream;
import java.util.Properties;

import org.slf4j.Logger;
import com.amalw.exceptions.FrameworkException;
import com.amalw.logging.FrameworkLogger;

/* ConfigManager is responsible for loading and managing configuration values
from the config.properties file. */

public class ConfigManager {

	private static final Properties PROPS = new Properties();
	private static final Logger logger = FrameworkLogger.getLogger(ConfigManager.class);
	private static final String CONFIG_FILE = "/config.properties";

	// Static block executes once to load configuration
	static {
		
		try (InputStream is = ConfigManager.class.getResourceAsStream(CONFIG_FILE)) {
			
			if (is == null) {
				throw new FrameworkException("Config file not found: " + CONFIG_FILE);
			}
			PROPS.load(is);
			logger.debug("Config file loaded: {}", CONFIG_FILE);

		} catch (Exception e) {
			logger.error("Failed to load config file: {}", CONFIG_FILE, e);
			throw new FrameworkException("Failed to load config file");
		}
	}

	private ConfigManager() {
	}

	// Get required property by key
	public static String get(String key) {

		// First check system properties from cmd line (-Dkey=value)
		String value = System.getProperty(key);

		if (value != null) {
			logger.debug("System property override used for key: {}", key);
		} else {
			value = PROPS.getProperty(key);
			logger.debug("Reading property: {}", key);
		}

		if (value == null || value.trim().isEmpty()) {
			logger.error("Missing configuration value for key: {}", key);
			throw new FrameworkException("Missing configuration value for key: " + key);

		}
		return value.trim();
	}

	// Get property with default value
	public static String get(String key, String defaultValue) {

		String value = System.getProperty(key);

		if (value == null || value.isBlank()) {
			value = PROPS.getProperty(key, defaultValue);
			logger.debug("Using default value for key: {}", key);
		}else {
			logger.debug("System override used for key: {}", key);
		}
		return value.trim();

	}

	// Get boolean property with default value (ex: headless=true)
	public static boolean getBoolean(String key, boolean defaultValue) {
		return Boolean.parseBoolean(get(key, String.valueOf(defaultValue)));
	}

	// Get integer property with default value (ex: timeout=30)
	public static int getInt(String key, int defaultValue) {
		try {
			return Integer.parseInt(get(key, String.valueOf(defaultValue)));

		} catch (NumberFormatException exception) {
			logger.error("Invalid integer config value for key: {}", key);
			throw new FrameworkException("Invalid integer value for key: " + key);
		}
	}

}
