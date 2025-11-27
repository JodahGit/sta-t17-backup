package team17.sta.model;

import java.util.HashMap;
import java.util.Set;

//Contributing Authors: Charlie Clayman
public class CohortData {
	private final int totalStudentsIndex = 0;
	private final int totalCoopIndex = 1;
	private final int totalFrederictonIndex = 2;
	private final int totalSaintJohnIndex = 3;
	private final int totalSweIndex = 4;
	private final int totalEng1Index = 5;
	HashMap<String, int[]> cohortDataByYear;
	
	public Set<String> getYears() {
		return cohortDataByYear.keySet();
	}
	
	// Contributing Authors: Charlie Clayman
	public CohortData(HashMap<String, int[]> cohortDataByYearIn) {
		cohortDataByYear = cohortDataByYearIn;
	}
	
	// Contributing Authors: Charlie Clayman
	public int getTotalStudents() {
		return sumData(totalStudentsIndex);
	}
	
	// Contributing Authors: Charlie Clayman
	public int getTotalCoop() {
		return sumData(totalCoopIndex);
	}
	
	// Contributing Authors: Charlie Clayman
	public int getTotalFredericton() {
		return sumData(totalFrederictonIndex);
	}
	
	// Contributing Authors: Charlie Clayman
	public int getTotalSaintJohn() {
		return sumData(totalSaintJohnIndex);
	}

	// Contributing Authors: Charlie Clayman
	public int getTotalSwe() {
		return sumData(totalSweIndex);
	}
	
	// Contributing Authors: Charlie Clayman
	public int getTotalEng1() {
		return sumData(totalEng1Index);
	}
	
	// Contributing Authors: Charlie Clayman
	public int getTotalStudents(String year) {
		return cohortDataByYear.get(year)[totalStudentsIndex];
	}
	
	// Contributing Authors: Charlie Clayman
	public int getTotalCoop(String year) {
		return cohortDataByYear.get(year)[totalCoopIndex];
	}
	
	// Contributing Authors: Charlie Clayman
	public int getTotalFredericton(String year) {
		return cohortDataByYear.get(year)[totalFrederictonIndex];
	}
	
	// Contributing Authors: Charlie Clayman
	public int getTotalSaintJohn(String year) {
		return cohortDataByYear.get(year)[totalSaintJohnIndex];
	}
	
	// Contributing Authors: Charlie Clayman
	public int getTotalSwe(String year) {
		return cohortDataByYear.get(year)[totalSweIndex];
	}
	
	// Contributing Authors: Charlie Clayman
	public int getTotalEng1(String year) {
		return cohortDataByYear.get(year)[totalEng1Index];
	}
	
	// Contributing Authors: Charlie Clayman
	private int sumData(int dataIndex) {
		int temp = 0;
		for (int[] arr : cohortDataByYear.values()) {
			temp += arr[dataIndex];
		}
		return temp;
	}
}
