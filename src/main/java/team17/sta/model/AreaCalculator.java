package team17.sta.model;

import java.util.ArrayList;
import java.util.HashMap;

//Authors: Judah Dairo Charlie Clayman, Alex Benton
public class AreaCalculator {
	
	//Authors: Judah Dairo Charlie Clayman, Alex Benton
	public static HashMap<String, int[]> calculateAreaDistribution(TranscriptService ts, SchemaService ss, ConfigService cs) {
		
		ArrayList<Transcript> transcriptList = ts.getTranscriptList();
		
		DistributionSchema ds = ss.getSchema();
		ConfigurationData cd = cs.getConfig();
		
		HashMap<String, int[]> courseAreas = new HashMap<String, int[]>();
		HashMap<String, Double> gradePointMap;
		HashMap<String, Double> creditHourMap;
		
		for(int i = 0; i < transcriptList.size(); i++) {
			Transcript t = transcriptList.get(i);
			gradePointMap = new HashMap<String, Double>();
			creditHourMap = new HashMap<String, Double>();
			
			for(int j = 0; j < t.getCourses().size(); j++) {
				Course course = t.getCourses().get(j);
				
				String currentCourse = course.getCourseNum();
				String areaKey = cs.getArea(currentCourse);
				if(areaKey == null) {
					areaKey = cd.getToBeReplaced(currentCourse);
					areaKey = cs.getArea(areaKey);
					if (areaKey == null) {
						areaKey = "OTHER";
					}
				}
				if(!courseAreas.containsKey(areaKey)) {
					courseAreas.put(areaKey,  new int[ds.getNumBins() + 1]);
				}
				
				if (!gradePointMap.containsKey(areaKey)) {
					gradePointMap.put(areaKey, (Double) 0.0);
				}
				double currSum = gradePointMap.get(areaKey).doubleValue();
				gradePointMap.put(areaKey, currSum + getGradePoints(course.getGradeLetter()) * course.getCreditHour());
				
				if (!creditHourMap.containsKey(areaKey)) {
					creditHourMap.put(areaKey, (Double) 0.0);
				}
				double currCrHr = creditHourMap.get(areaKey);
				creditHourMap.put(areaKey,(Double) currCrHr + course.getCreditHour());	
			}
			for (String key : gradePointMap.keySet()) {
				double gpa = gradePointMap.get(key).doubleValue()/creditHourMap.get(key).doubleValue();
				String letter = getGradeLetter(gpa);
				int bin = ds.findBin(letter);
				if (bin != -1) {
					if(!courseAreas.containsKey(key)) {
						courseAreas.put(key, new int[ds.getNumBins()+1]);
					}
					courseAreas.get(key)[bin] += 1;
					courseAreas.get(key)[ds.getNumBins()] += 1;
				}
			}
		}
		
		return courseAreas;
	}
	
	private static String getGradeLetter(double gpa) {
		String letter = "";
		if (gpa >= 4.3) {
			letter = "A+";
		}
		if (gpa >= 4 && gpa < 4.3) {
			letter = "A";
		}
		if (gpa >= 3.7 && gpa < 4) {
			letter = "A-";
		}
		if (gpa >= 3.3 && gpa < 3.7) {
			letter = "B+";
		}
		if (gpa >= 3.0 && gpa < 3.3) {
			letter = "B";
		}
		if (gpa >= 2.7 && gpa < 3.0) {
			letter = "B-";
		}
		if (gpa >= 2.3 && gpa < 2.7) {
			letter = "C+";
		}
		if (gpa >= 2.0 && gpa < 2.3) {
			letter = "C";
		}
		if (gpa >= 1.0 && gpa < 2.0) {
			letter = "D";
		}
		if (letter == "") {
			letter = "F";
		}
		return letter;
	}

	// Author: Charlie Clayman
	private static double getGradePoints(String grade) {
		double result;
		switch (grade) {
		case "A+":
			result = 4.3;
			break;
		case "A":
			result = 4.0;
			break;
		case "A-":
			result = 3.7;
			break;
		case "B+":
			result = 3.3;
			break;
		case "B":
			result = 3.0;
			break;
		case "B-":
			result = 2.7;
			break;
		case "C+":
			result = 2.3;
			break;
		case "C":
			result = 2.0;
			break;
		case "D":
			result = 1.0;
			break;
		default:
			result = 0;
			break;
		}
		return result;
	}
}