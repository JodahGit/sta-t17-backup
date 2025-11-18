package team17.sta.model;

import java.util.ArrayList;
import java.util.HashMap;

//Authors: Judah Dairo Charlie Clayman
public class AreaCalculator {
	
	//Authors: Judah Dairo Charlie Clayman
	public static HashMap<String, int[]> calculateAreaDistribution(ArrayList<String> filepaths, TranscriptReader tr, SchemaReader sr) {
		
		ArrayList<Transcipt> transcriptList = tr.readTranscripts(filepaths);
		HashMap<String, int[]> distributions = new HashMap<>();
		for(int i = 0; i < transcriptList.size(); i++) {
			for(int j = 0; j < transcriptList.get(i).getCourses().size; j++) {
				DistributionSchema ds = sr.readSchema();
				
				if(!distributions.containsKey(transcriptList.get(i).getCourses().get(j).getCourseNum )) {
					distributions.put(transcriptList.get(i).getCourses().get(j).getCourseNum, new int[ds.getNumBins() + 1]);
				}
				
				int bin = findBin(transcriptList.get(i).getCourses().get(j).getGradeLetter());
				if (bin != -1) {
					distributions.get(transcriptList.get(i).getCourses().get(j).getCourseNum())[bin] += 1;
				} else {
					System.out.printf("Error");
				}
				
				for (int k = 1; k < ds.getNumBins(); k++) {
					distributions.get(transcriptList.get(i).getCourses().get(j).getCourseNum())[ds.getNumBins()] += distributions.get(transcriptList.get(i).getCourses().get(j).getCourseNum())[k];
				}
			}
		}
		
		return distributions;
	}
}