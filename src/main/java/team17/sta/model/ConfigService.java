package team17.sta.model;

import java.io.File;

//Authors: Alex Benton, Daniel Ogunrinde, Judah Dairo,
public class ConfigService {

	private ConfigurationData configData;
	
	public ConfigService(File filePath, ConfigurationReader cr) {
		configData = cr.readConfig(filePath);
	}
	
	public ConfigurationData getConfig() {
		return configData;
	}
}
