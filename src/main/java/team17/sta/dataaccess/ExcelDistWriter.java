package team17.sta.dataaccess;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import team17.sta.model.DistWriter;

//Author - Daniel Ogunrinde, Judah Dairo
public class ExcelDistWriter implements DistWriter{

	@Override
	//Daniel Ogunrinde, Alex Benton
	public void writeRawDist(HashMap<String, int[]> rawDist, File file, ArrayList<String> titles) {
        Workbook wb = new XSSFWorkbook();
        Sheet sheet = wb.createSheet("RawDistribution");
		
        Row header = sheet.createRow(0);
        for (int i = 0; i < titles.size(); ++i) {
			header.createCell(i).setCellValue(titles.get(i));
		}
      
        int curRow = 1;
    	for(String key:rawDist.keySet()) {
            Row r = sheet.createRow(curRow);
            r.createCell(0).setCellValue(key);
            for(int i = 0; i < rawDist.get(key).length; i++ ) {
                r.createCell(i + 1).setCellValue(rawDist.get(key)[i]);
            }
    		curRow++;
    	}
      
        for (int c = 0; c < 3; c++){ 
            sheet.autoSizeColumn(c); 
        }
        if(file != null) {
    		try(FileOutputStream out = new FileOutputStream(file)){
    			wb.write(out);
    		} catch (FileNotFoundException e) {
				e.printStackTrace();
			} catch (IOException e) {
				e.printStackTrace();
			}finally {
				try {
					wb.close();
				}catch(IOException e) {
					e.printStackTrace();
				}
			}
		}
	}


	//Daniel
	@Override
	public Workbook writeSchema(ArrayList<String> schema) {
		
		Workbook wb = new XSSFWorkbook();
        Sheet sheet = wb.createSheet("Schema");
		

      
        int curRow = 0;
        for(String s: schema) {
        	Row r = sheet.createRow(curRow);
        	String[] stringArray = s.split(",");
        	
        	for(int i = 0; i < stringArray.length; i++ ) {
        		r.createCell(i).setCellValue(stringArray[i]);
        	}
        	curRow++;
            
        }

        
        System.out.println("Wrote to Schema.xlsx");
        return wb;
	}
	
	//Judah Dairo
	@Override
	public Workbook writeConfig(ArrayList<String> config) {

	    Workbook wb = new XSSFWorkbook();
	    Sheet sheet = wb.createSheet("Config");

	    int curRow = 0;
	    for (String line : config) {
	        Row r = sheet.createRow(curRow);
	        String[] parts = line.split(",");
	        for (int i = 0; i < parts.length; i++) {
	            r.createCell(i).setCellValue(parts[i].trim());
	        }
	        curRow++;
	    }

	    for (int c = 0; c < 6; c++) {
	        sheet.autoSizeColumn(c);
	    }

	    System.out.println("Wrote to Config.xlsx");
	    return wb;
	}


	
	//Judah Dairo, Alex Benton
	@Override
	public void writeAreaDist(HashMap<String, int[]> areaDist, File file, ArrayList<String> titles) {

		Workbook wb = new XSSFWorkbook();
		Sheet sheet = wb.createSheet("Area Distribution");
		 
		Row header = sheet.createRow(0);
		for (int i = 0; i < titles.size(); ++i) {
			header.createCell(i).setCellValue(titles.get(i));
		}
	    
	    int curRow = 1;
	    for(String key:areaDist.keySet()) {
	    	Row r = sheet.createRow(curRow);
	        r.createCell(0).setCellValue(key);
	        for(int i = 0; i < areaDist.get(key).length; i++ ) {
	            r.createCell(i + 1).setCellValue(areaDist.get(key)[i]);
	        }
			curRow++;
	    }
	    
	    for (int c = 0; c < 3; c++){ 
	    	sheet.autoSizeColumn(c); 
	    }
	    
	    System.out.println("Wrote to AreaDist.xlsx");
		if(file != null) {
    		try(FileOutputStream out = new FileOutputStream(file)){
    			wb.write(out);
    		} catch (FileNotFoundException e) {
				e.printStackTrace();
			} catch (IOException e) {
				e.printStackTrace();
			}finally {
				try {
					wb.close();
				}catch(IOException e) {
					e.printStackTrace();
				}
			}
		}
	}

}
