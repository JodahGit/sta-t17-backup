package main.java.team17.sta.model;

import java.util.ArrayList;
import java.util.HashMap;

//Authors: Judah Dairo Daniel Ogunrinde Alex benton
public class CalculateRawDistribution {
	
	//Authors: Judah Dairo Daniel Ogunrinde 
	public static HashMap<String, int[]> calculateRawDistribution(ArrayList<String> filepaths) {
		
		Arraylist<Transcipt> transcriptList = readTranscript(filepaths);//make sure to change this method to charlie's method
		HashMap<String, int[]> distributions = new HashMap<>();
		for(int i = 0; i < transcriptList.size(); i++) {
			for(int j = 0; j < transcriptList.get(i).getCourseList().size; j++) {
				DistributionSchema ds = FileReader.readSchema();
				

			}
		}
		//Return
		return distributions;
	}
}
