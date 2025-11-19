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
		int[] cohortData;
		
		for (int i = 0; i < transcriptList.size(); i++) {
			cohortData = new int[cohortDataSize];
			
		}
		
		return cohortDataByYear;
	}
}
