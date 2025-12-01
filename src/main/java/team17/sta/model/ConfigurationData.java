package team17.sta.model;
import java.util.HashMap;
import java.util.ArrayList;

//Contributing Authors: Charlie Clayman
public class ConfigurationData {
	private HashMap<String, ArrayList<String>> replacements;
	private HashMap<String, String> area;
	
	//Contributing Authors: Charlie Clayman
	public ConfigurationData(HashMap<String, ArrayList<String>> replacementsIn, HashMap<String, String> areaIn) {
		replacements = replacementsIn;
		area = areaIn;
	}
	
	//Contributing Authors: Charlie Clayman
	public ArrayList<String> getReplacements(String courseNum) {
		return replacements.get(courseNum);
	}
	
	//Contributing Authors: Charlie Clayman
	public String getArea(String courseNum) {
		return area.get(courseNum);
	}
	
	//Authors: Alex Benton, Charlie Clayman
	public String getToBeReplaced(String replaceNum) {
		String replace = null;
		for (String key : replacements.keySet()) {
			System.out.println(replacements.get(key));
			if (replacements.get(key).contains(replaceNum)) {
				replace = key;
			}
		}
		
		if (replace == null) {
			replaceNum = replaceNum.replaceAll("[^A-Z]", "") + "*";
			System.out.println(replaceNum);
			for (String key : replacements.keySet()) {
				if (replacements.get(key).contains(replaceNum)) {
					replace = key;
				}
			}
		}
		return replace;
	}
}