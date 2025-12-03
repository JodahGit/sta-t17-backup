package team17.sta.model;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;

import org.apache.poi.ss.usermodel.Workbook;

//Author Daniel Ogunrinde, Alex Benton
public interface DistWriter {
	public void writeRawDist(HashMap<String, int[]> rawDist, File file, ArrayList<String> titles);
	public void writeAreaDist(HashMap<String, int[]> areaDist, File file, ArrayList<String> titles);	
	public Workbook writeSchema(ArrayList<String> schema);
	public Workbook writeConfig(ArrayList<String> config);
}
