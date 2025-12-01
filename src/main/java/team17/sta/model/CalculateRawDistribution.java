package team17.sta.model;

import java.util.ArrayList;
import java.util.HashMap;

//Authors: Judah Dairo, Daniel Ogunrinde, Alex benton
public class CalculateRawDistribution {
	
	//Authors: Judah Dairo Daniel Ogunrinde Alex Benton
	public static HashMap<String, int[]> calculateRawDistribution(TranscriptService ts, SchemaService ss, ConfigService cs) {
		
		ArrayList<Transcript> transcriptList = ts.getTranscriptList();
		HashMap<String, int[]> distributions = new HashMap<>();
		DistributionSchema ds = ss.getSchema();
		
		for(int i = 0; i < transcriptList.size(); i++) {
			
			HashMap<String, int[]> failedCoreCourses = new HashMap<>();
			
			for(int j = 0; j < transcriptList.get(i).getCourses().size(); j++) {
				
				String currentCourseNum = transcriptList.get(i).getCourses().get(j).getCourseNum();
				String currentCourseGrade = transcriptList.get(i).getCourses().get(j).getGradeLetter();
								
				if(!distributions.containsKey(currentCourseNum)) {
					distributions.put(currentCourseNum, new int[ds.getNumBins() + 1]);
				}
				String area = "";
				if(cs.hasArea(currentCourseNum)) {
					area = cs.getArea(currentCourseNum);
				}
				boolean failed = false;
				if(area.equalsIgnoreCase("Fundamental")) {
					failed = handleFails(failedCoreCourses, currentCourseNum, currentCourseGrade);
				}
				if (!failed) {
					int bin = ds.findBin(currentCourseGrade); 
					if (bin != -1) {
						distributions.get(currentCourseNum)[bin] += 1;
						distributions.get(currentCourseNum)[ds.getNumBins()] += 1;
					} else {
						System.out.print("Non Grade Course Detected ->");
						System.out.println(currentCourseGrade);
		
					}
				}
				/*
				for (int k = 0; k < ds.getNumBins(); k++) {
					distributions.get(currentCourseNo)[ds.getNumBins()] += distributions.get(currentCourseNo)[k];
				}*/
			}
			addCoreFails(failedCoreCourses, distributions, ds);
		}
		return distributions;
	}

	//Authors: Alex Benton
	private static void addCoreFails(HashMap<String, int[]> failedCourses, HashMap<String, int[]> distribution,
			DistributionSchema ds) {
		failedCourses.forEach((k, v) -> {
			String overallGrade = "F";
			if (v[0] > v[1]) {
				overallGrade = "D";
			}
			int binNum = ds.findBin(overallGrade);
			distribution.get(k)[binNum] +=1;
		});
	}

	//Authors: Alex Benton
	private static boolean handleFails(HashMap<String, int[]> failedList, String courseNum,
			String courseGrade) {
		boolean failed = false;
		if (courseGrade.equals("D") || courseGrade.equals("F")) {
			int place = 0;
			if (courseGrade.equals("F")) {
				place = 1;
			}
			if (!failedList.containsKey(courseNum)) {
				failedList.put(courseNum, new int[2]);
			}
			failed = true;
			failedList.get(courseNum)[place] += 1;
		}
		return failed;
	}
}
