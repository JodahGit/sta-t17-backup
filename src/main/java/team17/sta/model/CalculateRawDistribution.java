package team17.sta.model;

import java.util.ArrayList;
import java.util.HashMap;

//Authors: Judah Dairo Daniel Ogunrinde Alex benton
public class CalculateRawDistribution {
	
	//Authors: Judah Dairo Daniel Ogunrinde Alex Benton
	public static HashMap<String, int[]> calculateRawDistribution(TranscriptService ts, SchemaService ss, ConfigService cs) {
		
		ArrayList<Transcript> transcriptList = ts.getTranscriptList();
		HashMap<String, int[]> distributions = new HashMap<>();
		for(int i = 0; i < transcriptList.size(); i++) {
			for(int j = 0; j < transcriptList.get(i).getCourses().size(); j++) {
				
				String currentCourseNum = transcriptList.get(i).getCourses().get(j).getCourseNum();
				String currentCourseGrade = transcriptList.get(i).getCourses().get(j).getGradeLetter();

				DistributionSchema ds = ss.getSchema();
				
				if(!distributions.containsKey(currentCourseNum)) {
					distributions.put(currentCourseNum, new int[ds.getNumBins() + 1]);
				}
				
				int bin = ds.findBin(currentCourseGrade); 
				if (bin != -1) {
					distributions.get(currentCourseNum)[bin] += 1;
					distributions.get(currentCourseNum)[ds.getNumBins()] += 1;
				} else {
					System.out.print("Non Grade Course Detected ->");
					System.out.println(currentCourseGrade);

				}
				/*
				for (int k = 0; k < ds.getNumBins(); k++) {
					distributions.get(currentCourseNo)[ds.getNumBins()] += distributions.get(currentCourseNo)[k];
				}*/
			}
		}
		return distributions;
	}
}
