package team17.sta.model;

import java.util.ArrayList;
import java.util.HashMap;

//Authors: Judah Dairo Charlie Clayman
public class AreaCalculator {
	
	//Authors: Judah Dairo Charlie Clayman
	public static HashMap<String, int[]> calculateAreaDistribution(TranscriptService ts, SchemaService ss) {
		
		ArrayList<Transcript> transcriptList = ts.getTranscriptList();
		
		DistributionSchema ds = ss.getSchema();//1 This gets schema once
		// HashMap<String, int[]> distributions = new HashMap<>();  2 Not Needed
		HashMap<String, int[]> areaDistributions = new HashMap<>();
		for(int i = 0; i < transcriptList.size(); i++) {
			Transcript t = transcriptList.get(i);
			String courseLetters;
			String currentCourse;
			
			currentCourse = transcriptList.get(i).getCourses().get(0).getCourseNum();
			courseLetters = currentCourse.replaceAll("[^0-9]", "");
			areaDistributions.put(courseLetters + "*", new int[5]);
			
			for(int j = 0; j < transcriptList.get(i).getCourses().size(); j++) {
				DistributionSchema ds = ss.getSchema();
				
				if(!distributions.containsKey(transcriptList.get(i).getCourses().get(j).getCourseNum() )) {
					distributions.put(transcriptList.get(i).getCourses().get(j).getCourseNum(), new int[ds.getNumBins() + 1]);
				}
				
				int bin = ds.findBin(transcriptList.get(i).getCourses().get(j).getGradeLetter());
				if (bin != -1) {
					distributions.get(transcriptList.get(i).getCourses().get(j).getCourseNum())[bin] += 1;
				} else {
					System.out.printf("Error");
				}
				
				if (transcriptList.get(i).getCourses().get(j).getCourseNum().replaceAll("[^0-9]", "").equals(courseLetters)) {
					areaDistributions.get(courseLetters + "*") += distributions.get(transcriptList.get(i).getCourses().get(j).getCourseNum());
				} else {
					
				}
			
				for (int k = 1; k < ds.getNumBins(); k++) {
					distributions.get(transcriptList.get(i).getCourses().get(j).getCourseNum())[ds.getNumBins()] += distributions.get(transcriptList.get(i).getCourses().get(j).getCourseNum())[k];
				}
			}
		}
		return distributions;
	}
}