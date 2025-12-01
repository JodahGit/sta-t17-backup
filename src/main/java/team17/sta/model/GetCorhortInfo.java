package team17.sta.model;
import java.util.ArrayList;
import java.util.HashMap;

//Contributing Authors: Charlie Clayman
public class GetCorhortInfo {
	private final String COOP_NAME = "CSCOOP";
	private final String FREDERICTON_NAME = "FR";
	private final String SAINT_JOHN_NAME = "SJ";
	private final String SWE_NAME = "SWE";
	private final String ENG_NAME = "ENG-1";
	private final int COHORT_DATA_SIZE = 6;
	private final int TOTAL_STUDENTS_INDEX = 0;
	private final int TOTAL_COOP_INDEX = 1;
	private final int TOTAL_FREDERICTON_INDEX = 2;
	private final int TOTAL_SAINT_JOHN_INDEX = 3;
	private final int TOTAL_SWE_INDEX = 4;
	private final int TOTAL_ENG_INDEX = 5;
	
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
					cohortDataByYear.put(termToYear(currentCourse.getTerm()), new int[COHORT_DATA_SIZE]);
				}
				
				if (currentCourse.getCampus().equals(FREDERICTON_NAME)) {
					cohortDataByYear.get(termToYear(currentCourse.getTerm()))[TOTAL_FREDERICTON_INDEX] += 1;
				} else if (currentCourse.getCampus().equals(SAINT_JOHN_NAME)) {
					cohortDataByYear.get(termToYear(currentCourse.getTerm()))[TOTAL_SAINT_JOHN_INDEX] += 1;
				}
				if (currentCourse.getAdditionalTags().contains(SWE_NAME)) {
					cohortDataByYear.get(termToYear(currentCourse.getTerm()))[TOTAL_SWE_INDEX] += 1;
				}
				if (currentCourse.getAdditionalTags().contains(ENG_NAME)) {
					cohortDataByYear.get(termToYear(currentCourse.getTerm()))[TOTAL_ENG_INDEX] += 1;
				}
				if (currentCourse.getCourseNum().equals(COOP_NAME)) {
					cohortDataByYear.get(termToYear(currentCourse.getTerm()))[TOTAL_COOP_INDEX] += 1;
				}

			}
			cohortDataByYear.get(termToYear(currentCourse.getTerm()))[TOTAL_STUDENTS_INDEX] += 1;
		}
		
		return new CohortData(cohortDataByYear);
	}
	
	// Contributing Authors: Charlie Clayman
	private String termToYear(String term) {
		return term.substring(0, 4);
	}
}
