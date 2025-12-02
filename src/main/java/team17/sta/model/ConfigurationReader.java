package team17.sta.model;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;

//Authors: Alex Benton
public interface ConfigurationReader {
	public ConfigurationData readConfig(File filePath);
	public HashMap<Integer, ArrayList<String>> getConfigHash();
}
