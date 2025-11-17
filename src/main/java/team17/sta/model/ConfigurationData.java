package team17.sta.model;
import java.util.HashMap;
import java.util.ArrayList;

public class ConfigurationData {
	private HashMap<String, ArrayList<String>> replacements;
	private HashMap<String, String> area;
	
	public ConfigurationData(HashMap<String, ArrayList<String>> replacementsIn, HashMap<String, String> areaIn) {
		replacements = replacementsIn;
		area = areaIn;
	}
	
	public ArrayList<String> getReplacements(String courseNum) {
		return replacements.get(courseNum);
	}
	
	public String getArea(String courseNum) {
		return area.get(courseNum);
	}
}