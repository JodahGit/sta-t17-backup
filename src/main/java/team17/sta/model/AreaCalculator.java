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
		HashMap<String, int[]> areaDistributions = new HashMap<>();
		
		ArrayList<String> currentReplacements;
		for(int i = 0; i < transcriptList.size(); i++) {
			Transcript t = transcriptList.get(i);
			
			for(int j = 0; j < t.getCourses().size(); j++) {
				Course course = t.getCourses().get(j);
				
				String currentCourse = course.getCourseNum();
				String courseLetters = currentCourse.replaceAll("[^A-Z]", ""); //was "[^0-9]", ""
				String areaKey = cs.getArea(currentCourse);
				if(areaKey == null) {
					
				}
				if(!courseAreas.containsKey(areaKey)) {
					courseAreas.put(areaKey,  new int[ds.getNumBins() + 1]);
					//courseAreas.get(cs.getArea(currentCourse)).add(currentCourse);
				} else {
					//courseAreas.get(cs.getArea(currentCourse)).add(currentCourse);
				}
				
				/*if(!areaDistributions.containsKey(areaKey)) {
					areaDistributions.put(areaKey, new int[ds.getNumBins() + 1]);
					
				}*/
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
					System.out.printf("Error");
				}
			}
		}
		return courseAreas;
	}
}