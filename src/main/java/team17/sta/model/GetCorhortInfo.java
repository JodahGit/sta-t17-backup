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
	
	public GetCorhortInfo() {};
	
	// Contributing Authors: Charlie Clayman
	public CohortData getCohortData(TranscriptService ts) {
		ArrayList<Transcript> transcriptList = ts.getTranscriptList();
		HashMap<String, int[]> cohortDataByYear = new HashMap<String, int[]>();
		
		Course currentCourse = null;
		
		for (int i = 0; i < transcriptList.size(); i++) {
			for (int j = 0; j < transcriptList.get(i).getCourses().size(); j++) {
				currentCourse = transcriptList.get(i).getCourses().get(j);
				
				if (!cohortDataByYear.containsKey(termToYear(currentCourse.getTerm()))) {
					cohortDataByYear.put(termToYear(currentCourse.getTerm()), new int[cohortDataSize]);
				}
				
				if (currentCourse.getCampus().equals(frederictonName)) {
					cohortDataByYear.get(termToYear(currentCourse.getTerm()))[2] += 1;
				} else if (currentCourse.getCampus().equals(saintJohnName)) {
					cohortDataByYear.get(termToYear(currentCourse.getTerm()))[3] += 1;
				}
				if (currentCourse.getAdditionalTags().contains(softwareEngineeringName)) {
					cohortDataByYear.get(termToYear(currentCourse.getTerm()))[4] += 1;
				}
				if (currentCourse.getAdditionalTags().contains(engineeringName)) {
					cohortDataByYear.get(termToYear(currentCourse.getTerm()))[5] += 1;
				}
				if (currentCourse.getCourseNum().equals(coopName)) {
					cohortDataByYear.get(termToYear(currentCourse.getTerm()))[1] += 1;
				}

			}
			cohortDataByYear.get(termToYear(currentCourse.getTerm()))[1] += 1;
		}
		
		return new CohortData(cohortDataByYear);
	}
	
	// Contributing Authors: Charlie Clayman
	private String termToYear(String term) {
		return term.substring(0, 4);
	}
}
