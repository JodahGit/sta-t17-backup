package team17.sta.model;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;

//Authors: Alex Benton, Daniel Ogunrinde, Judah Dairo, Charlie Clayman
public class ConfigService {

	private File filepath;
	private ConfigurationReader cReader;
	private ConfigurationData configData;
	
	public ConfigService(ConfigurationReader cr) {
		this.cReader = cr;
		configData = null;
	}
	
	//Author Daniel
	//this method updates any time the user clicks on browse and select files.
	public void updateConfigFile (File filepath) {
		if(filepath != null) {
			this.filepath = filepath;
			//the 2 lines below are only for quick debugging
			syncConfigData();
			tempTestConfigReader();
		}
	}
	
	//Author Daniel
	//the sync method will get the most recent file upload in the browse tab
	//and pass it to the config reader.
	public void syncConfigData() {
		configData = cReader.readConfig(filepath);
	}
	
	public ConfigurationData getConfig() {
		return configData;
	}
	
	//Author Judah Dairo
	public HashMap<Integer, ArrayList<String>> getConfigHash() {  
        return cReader.getConfigHash();                          
    }
	
	//Author Daniel - temp method to quick check if config reader works properly
	public void tempTestConfigReader() {
			System.out.println("Config===========================================");
			System.out.println("");	
			
	}

	public boolean hasArea(String currentCourseNum) {
		if (configData == null) {
	        return false;
	    }
		
		if (configData.getArea(currentCourseNum) != null) {
			return true;
		}
		return false;
	}
	
	public String getArea(String currentCourseNum) {
		if (configData == null) {
	        return null;
	    }
		
		if (hasArea(currentCourseNum)) {
			return configData.getArea(currentCourseNum);
		}
		return null;
	}
}
