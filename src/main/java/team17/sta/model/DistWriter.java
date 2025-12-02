package team17.sta.model;

import java.util.ArrayList;
import java.util.HashMap;

import org.apache.poi.ss.usermodel.Workbook;

//Author Daniel Ogunrinde
public interface DistWriter {
	public Workbook writeRawDist(HashMap<String, int[]> rawDist);


	
	public Workbook writeSchema(ArrayList<String> schema);

	public Workbook writeAreaDist(HashMap<String, int[]> areaDist);

}
