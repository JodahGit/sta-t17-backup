package team17.sta.model;
import java.util.ArrayList;
import java.util.HashMap;

public class GetCorhortInfo {
	private final String coopName = "CO-OP WORK TERM";
	private final String frederictonName = "FR";
	private final String saintJohnName = "SJ";
	private final int cohortDataSize = 6;
	public HashMap<Integer, int[]> getCohortData(TranscriptService ts) {
		ArrayList<Transcript> transcriptList = ts.getTranscriptList();
		HashMap<Integer, int[]> cohortDataByYear = new HashMap<Integer, int[]>();
		int[] cohortData = new int[cohortDataSize];
		
		int totalStudents = 0;
		int totalCoop = 0;
		int totalFredericton = 0;
		int totalSaintJohn = 0;
		int totalSWE = 0;
		int totalENG1 = 0;
		Course currentCourse;
		
		for (int i = 0; i < transcriptList.size(); i++) {
			for (int j = 0; j < transcriptList.get(i).getCourses().size(); j++) {
				currentCourse = transcriptList.get(i).getCourses().get(j);
				if (currentCourse.getCampus().equals(frederictonName)) {
					totalFredericton++;
				} else if (currentCourse.getCampus().equals(saintJohnName)) {
					totalSaintJohn++;
				}
				
			}
			totalStudents++;
		}
		
		return cohortDataByYear;
	}
}
