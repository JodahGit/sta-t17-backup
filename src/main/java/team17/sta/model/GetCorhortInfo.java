package team17.sta.model;
import java.util.ArrayList;
import java.util.HashMap;

//Contributing Authors: Charlie Clayman
public class GetCorhortInfo {
	private final String coopName = "CO-OP WORK TERM";
	private final String frederictonName = "FR";
	private final String saintJohnName = "SJ";
	private final String softwareEngineeringName = "SWE";
	private final String engineeringName = "ENG-1";
	private final int cohortDataSize = 6;
	
	// Contributing Authors: Charlie Clayman
	public HashMap<Integer, int[]> getCohortData(TranscriptService ts) {
		ArrayList<Transcript> transcriptList = ts.getTranscriptList();
		HashMap<String, int[]> cohortDataByYear = new HashMap<String, int[]>();
		ArrayList<String> previousYears = new ArrayList<String>();
		int[] cohortData = new int[cohortDataSize];
		
		int totalStudents = 0;
		int totalCoop = 0;
		int totalFredericton = 0;
		int totalSaintJohn = 0;
		int totalSwe = 0;
		int totalEng1 = 0;
		Course currentCourse;
		
		for (int i = 0; i < transcriptList.size(); i++) {
			for (int j = 0; j < transcriptList.get(i).getCourses().size(); j++) {
				currentCourse = transcriptList.get(i).getCourses().get(j);
				
				if (!previousYears.isEmpty()) {
					if (previousYears.contains(currentCourse.getTerm())) {
						
					}
				}
				
				if (currentCourse.getCampus().equals(frederictonName)) {
					totalFredericton++;
				} else if (currentCourse.getCampus().equals(saintJohnName)) {
					totalSaintJohn++;
				}
				if (currentCourse.getAdditionalTags().contains(softwareEngineeringName)) {
					totalSwe++;
				}
				if (currentCourse.getAdditionalTags().contains(engineeringName)) {
					totalEng1++;
				}
				/*if (currentCourse.get) {
					
				}*/
			}
			totalStudents++;
		}
		
		return cohortDataByYear;
	}
	
	// Contributing Authors: Charlie Clayman
	private String termToYear(String term) {
		return term.substring(0, 4);
	}
}
