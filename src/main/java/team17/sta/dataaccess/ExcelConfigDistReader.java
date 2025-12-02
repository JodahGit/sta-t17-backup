package team17.sta.dataaccess;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Optional;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import team17.sta.model.Bin;
import team17.sta.model.ConfigurationData;
import team17.sta.model.ConfigurationReader;
import team17.sta.model.DistributionSchema;
import team17.sta.model.SchemaReader;

//Authors: Alex Benton, Charlie Clayman, Daniel, Judah
public class ExcelConfigDistReader implements ConfigurationReader, SchemaReader{

	private HashMap<Integer, ArrayList<String>> schemaHash;
	private HashMap<Integer, ArrayList<String>> configHash;
	//Contributing Authors: Charlie Clayman
	public ConfigurationData readConfig(File filePath) {
		ConfigurationData data = null;
		HashMap<String, ArrayList<String>> replacementsMap = new HashMap<String, ArrayList<String>>();
		HashMap<String, String> areaMap = new HashMap<String, String>();
		
		configHash = new HashMap<Integer, ArrayList<String>>();
		try {
			FileInputStream f = new FileInputStream(filePath);
			Workbook workbook = new XSSFWorkbook(f);
			
			Sheet sheet = workbook.getSheetAt(0);
			
			Iterator<Row> row = sheet.iterator();
			row.next();
			
			String courseNum;
			String area;
			ArrayList<String> replacements;
			Row curr;
			while (row.hasNext()) {
				replacements = new ArrayList<String>();
				curr = row.next();
				Iterator<Cell> cells = curr.iterator();
				try {
					courseNum = getCellValue(cells.next()).get();				
					area = getCellValue(cells.next()).get();
					while(cells.hasNext()) {
						replacements.add(cells.next().getStringCellValue());
					}
					
					replacementsMap.put(courseNum, replacements);
					areaMap.put(courseNum, area);
					System.out.println(replacementsMap.get(courseNum) + " after");
					data = new ConfigurationData(replacementsMap, areaMap);
					                       
                    ArrayList<String> rowData = new ArrayList<>();    
                    rowData.add(courseNum);                           
                    rowData.add(area);                               
                    rowData.addAll(replacements);                    
                    configHash.put(curr.getRowNum(), rowData);       
				} catch (IllegalArgumentException e) {
					System.out.println("Error parsing configuration at this line: "+ e.getMessage());
				}
			}
			
			workbook.close();
		} catch (IOException e) {
			System.out.println("IO error! See below:");
			e.printStackTrace();
		}
				
		return data;
	}
	
	//Authors: Alex Benton
	public DistributionSchema readSchema(File filePath) {
		schemaHash = new HashMap<Integer, ArrayList<String>>();
		DistributionSchema schema = new DistributionSchema();
		try (FileInputStream f = new FileInputStream(filePath);
			Workbook workbook = new XSSFWorkbook(f);) {
			Sheet sheet = workbook.getSheetAt(0);
			Iterator<Row> row = sheet.iterator();
			Row curr;
			while (row.hasNext()) {
				curr = row.next();
				Iterator<Cell> cells = curr.iterator();
				Bin bin = new Bin(cells.next().getStringCellValue());
				ArrayList<String> data = new ArrayList<String>();
				data.add(bin.getBinTitle());
				while(cells.hasNext()) {
					String cellValue = cells.next().getStringCellValue();
					bin.addValue(cellValue);
					data.add(cellValue);
				}
				schema.addBin(bin);
				schemaHash.put(curr.getRowNum(), data);
			}
		} catch	(IllegalArgumentException e) {
			System.out.println("Missing schema sheet: " + e.getMessage());
		} catch (IOException e) {
			System.out.println("Error parsing schema: " + e.getMessage());
		}
		return schema;
	}
	
	//Contributing Authors: Charlie Clayman
	private static Optional<String> getCellValue(Cell cell) {
		if (cell == null) {
			throw new IllegalArgumentException("Missing course number or area");
		}
        switch (cell.getCellType()) {
            case STRING:
                return Optional.of(cell.getStringCellValue());
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell))
                    return Optional.of(cell.getStringCellValue());
                else
                    return Optional.of(cell.getStringCellValue());
            case BOOLEAN:
                return Optional.of(cell.getStringCellValue());
            case FORMULA:
                return Optional.of(cell.getStringCellValue()); // not raw formula
            default:
                return Optional.empty();
        }
	}
	
	
	//Authors: Daniel, Judah Dairo
	@Override
	public HashMap<Integer, ArrayList<String>> getSchemaHash() {
		return schemaHash;
	}
	
	@Override
    public HashMap<Integer, ArrayList<String>> getConfigHash() {  
        return configHash;                                        
    }
}
