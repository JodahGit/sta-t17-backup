package team17.sta.dataaccess;
import java.io.IOException;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import team17.sta.model.ConfigurationData;

import org.apache.poi.ss.usermodel.*;
import java.io.FileInputStream;
import java.util.*;

public class FileReader {
		//String filePath = "data/Default Configuration.xlsx";
		public static ConfigurationData readConfig(String filePath) {
			ConfigurationData data;
			HashMap<String, ArrayList<String>> replacementsMap = new HashMap<String, ArrayList<String>>();
			HashMap<String, String> areaMap = new HashMap<String, String>();
			try {
				FileInputStream f = new FileInputStream(filePath);
				Workbook workbook = new XSSFWorkbook(f);
				
				Sheet sheet = workbook.getSheetAt(0);
				
				Iterator<Row> row = sheet.iterator();
				//skips headers (we don't need them since it's standardized below)
				row.next();
				
				// Read it.
				String courseNum;
				String area;
				ArrayList<String> replacements = new ArrayList<String>();
				Row curr;
				while (row.hasNext()) {
					curr = row.next();
					Iterator<Cell> cells = curr.iterator();
				    // Again, bad, it could definitely be improved, but these values will exist.
					try {
						courseNum = getCellValue(cells.next()).get();				
						area = getCellValue(cells.next()).get();
						while(cells.hasNext()) {
							//hasNext automatically accounts for null values
							replacements.add(cells.next().getStringCellValue());
						}
						
						replacementsMap.put(courseNum, replacements);
						areaMap.put(courseNum, area);
						replacements.clear();
						
						data = new ConfigurationData(replacementsMap, areaMap);
					} catch (IllegalArgumentException e) {
						System.out.println("Error parsing configuration at this line: "+ e.getMessage());
					}
				}
				
				workbook.close();
			} catch (IOException e) {
				System.out.println("IO error! See below:");
				e.printStackTrace();
			}
		}
	//we only want name values. either notify error or just assume other type is name (as below)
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

}