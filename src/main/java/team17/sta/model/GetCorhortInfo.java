package team17.sta.model;
import java.util.ArrayList;
import java.util.HashMap;

//Contributing Authors: Charlie Clayman
public class GetCorhortInfo {
	private final String coopName = "CSCOOP";
	private final String frederictonName = "FR";
	private final String saintJohnName = "SJ";
	private final String softwareEngineeringName = "SWE";
	private final String engineeringName = "ENG-1";
	private final int cohortDataSize = 6;
	
	// Contributing Authors: Charlie Clayman
	public HashMap<String, int[]> getCohortData(TranscriptService ts) {
		ArrayList<Transcript> transcriptList = ts.getTranscriptList();
		HashMap<String, int[]> cohortDataByYear = new HashMap<String, int[]>();
		int[] cohortData = new int[cohortDataSize];
		
		int totalCoop = 0;
		int totalFredericton = 0;
		int totalSaintJohn = 0;
		int totalSwe = 0;
		int totalEng1 = 0;
		Course currentCourse;
		
		for (int i = 0; i < transcriptList.size(); i++) {
			for (int j = 0; j < transcriptList.get(i).getCourses().size(); j++) {
				currentCourse = transcriptList.get(i).getCourses().get(j);
				
				if (!cohortDataByYear.containsKey(termToYear(currentCourse.getTerm()))) {
					cohortDataByYear.put(termToYear(currentCourse.getTerm()), new int[cohortDataSize]);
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
				if (currentCourse.getCourseNum().equals(coopName)) {
					totalCoop++;
				}
				
				cohortDataByYear.get(termToYear(currentCourse.getTerm()))[1] += totalCoop;
				cohortDataByYear.get(termToYear(currentCourse.getTerm()))[2] += totalFredericton;
				cohortDataByYear.get(termToYear(currentCourse.getTerm()))[3] += totalSaintJohn;
				cohortDataByYear.get(termToYear(currentCourse.getTerm()))[4] += totalSwe;
				cohortDataByYear.get(termToYear(currentCourse.getTerm()))[5] += totalEng1;
			}
			cohortDataByYear.get(termToYear(currentCourse.getTerm()))[1] += 1;
		}
		
		return cohortDataByYear;
	}
	
	// Contributing Authors: Charlie Clayman
	private String termToYear(String term) {
		return term.substring(0, 4);
	}
}
