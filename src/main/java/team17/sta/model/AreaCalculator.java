package team17.sta.model;

import java.util.ArrayList;
import java.util.HashMap;

//Authors: Judah Dairo Charlie Clayman
public class AreaCalculator {
	
	//Authors: Judah Dairo Charlie Clayman
	public static HashMap<String, int[]> calculateAreaDistribution(TranscriptService ts, SchemaService ss, ConfigService cs) {
		
		ArrayList<Transcript> transcriptList = ts.getTranscriptList();
		
		DistributionSchema ds = ss.getSchema();//1 This gets schema once
		ConfigurationData cd = cs.getConfig();
		
		HashMap<String, int[]> courseAreas = new HashMap<String, int[]>();

		HashMap<String, ArrayList<Double>> gradePointMap = new HashMap<String, ArrayList<Double>>();
		HashMap<String, ArrayList<Double>> creditHourMap = new HashMap<String, ArrayList<Double>>();
		
		ArrayList<String> currentReplacements;
		for(int i = 0; i < transcriptList.size(); i++) {
			Transcript t = transcriptList.get(i);
			
			for(int j = 0; j < t.getCourses().size(); j++) {
				Course course = t.getCourses().get(j);
				
				String currentCourse = course.getCourseNum();
				String areaKey = cs.getArea(currentCourse);
				if(areaKey == null) {
					areaKey = cd.getToBeReplaced(currentCourse);
					areaKey = cs.getArea(areaKey);
					if (areaKey == null) {
						areaKey = "Other";
					}
				}
				if(!courseAreas.containsKey(areaKey)) {
					courseAreas.put(areaKey,  new int[ds.getNumBins() + 1]);
					//courseAreas.get(cs.getArea(currentCourse)).add(currentCourse);
				} else {
					//courseAreas.get(cs.getArea(currentCourse)).add(currentCourse);
				}
				
				if (!gradePointMap.containsKey(areaKey)) {
					gradePointMap.put(areaKey, new ArrayList<Double>());
				}
				gradePointMap.get(areaKey).add(getGradePoints(course.getGradeLetter()));
				
				if (!creditHourMap.containsKey(areaKey)) {
					creditHourMap.put(areaKey, new ArrayList<Double>());
				}
				creditHourMap.get(areaKey).add(course.getCreditHour());
				
				currentReplacements = cd.getReplacements(currentCourse);
				
				int [] counts = courseAreas.get(areaKey);
				
				int bin = ds.findBin(course.getGradeLetter());
				if (bin != -1) {
					counts[bin] += 1;
					counts[ds.getNumBins()] = 0;
					for(int k = 0; k < ds.getNumBins(); k++) {
						counts[ds.getNumBins()] += counts[k];
					}
				} else {
				}
			}
		}
		return courseAreas;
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