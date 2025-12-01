package team17.sta.model;

import java.util.HashMap;

import org.apache.poi.ss.usermodel.Workbook;

//Author Daniel Ogunrinde
public interface DistWriter {
	public Workbook writeRawDist(HashMap<String, int[]> rawDist);

	public Workbook addRawDist(HashMap<String, int[]> dist, String filePath);
}
