package team17.sta.dataaccess;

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
	//Daniel Ogunrinde
	public Workbook writeRawDist(HashMap<String, int[]> rawDist) {
        Workbook wb = new XSSFWorkbook();
        Sheet sheet = wb.createSheet("RawDistribution");
		
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("Course");
        header.createCell(1).setCellValue("Excced");
        header.createCell(2).setCellValue("Meets");
        header.createCell(3).setCellValue("Marginal");
        header.createCell(4).setCellValue("Fails");
        header.createCell(5).setCellValue("N");
      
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
        /*
        // this is temporarily disabled because the wb is being closed in the model
        try (FileOutputStream fos = new FileOutputStream("RawDist.xlsx")){
            wb.write(fos);
        }
        catch (IOException e){
            e.printStackTrace();
        }
        
        try{ 
            wb.close();
        } 
        catch (IOException e){ 
            e.printStackTrace();
        }*/
        
        System.out.println("Wrote to RawDist.xlsx");
        return wb;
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


	
	
	@Override
	//Judah Dairo
	public Workbook writeAreaDist(HashMap<String, int[]> areaDist) {
		Workbook wb = new XSSFWorkbook();
		Sheet sheet = wb.createSheet("Area Distribution");
		 
		Row header = sheet.createRow(0);
		header.createCell(0).setCellValue("Area");
		header.createCell(1).setCellValue("Excced");
	    header.createCell(2).setCellValue("Meets");
	    header.createCell(3).setCellValue("Marginal");
	    header.createCell(4).setCellValue("Fails");
	    header.createCell(5).setCellValue("N");
	    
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
	    return wb;
	}

}
