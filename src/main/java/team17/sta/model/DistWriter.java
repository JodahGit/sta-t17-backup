package team17.sta.model;

import java.io.File;
import java.util.HashMap;

import org.apache.poi.ss.usermodel.Workbook;

//Author Daniel Ogunrinde
public interface DistWriter {
	public void writeRawDist(HashMap<String, int[]> rawDist, File file);
	public void writeAreaDist(HashMap<String, int[]> areaDist, File file);
}
