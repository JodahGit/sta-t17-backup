package team17.sta.dataaccess;
import java.io.IOException;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import team17.sta.model.Bin;
import team17.sta.model.ConfigurationData;
import team17.sta.model.DistributionSchema;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Optional;
import java.io.File;
import java.io.FileNotFoundException;

//Authors: Alex Benton, Charlie Clayman
public class FileReader {
	
		//Contributing Authors: Charlie Clayman
		public ConfigurationData readConfig(String filePath) {
			ConfigurationData data = null;
			HashMap<String, ArrayList<String>> replacementsMap = new HashMap<String, ArrayList<String>>();
			HashMap<String, String> areaMap = new HashMap<String, String>();
			FileInputStream f = null;
			Workbook workbook = null;
			try {
				f = new FileInputStream(filePath);
				workbook = new XSSFWorkbook(f);
				
				Sheet sheet = workbook.getSheetAt(0);
				
				Iterator<Row> row = sheet.iterator();
				row.next();
				
				String courseNum;
				String area;
				ArrayList<String> replacements = new ArrayList<String>();
				Row curr;
				while (row.hasNext()) {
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
			} finally {
				try {
					f.close();
					workbook.close();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			
		return data;
	}
		
	//Authors: Charlie Clayman, Alex Benton
	public ArrayList<Transcript> readTranscripts(ArrayList<String> filePaths) {
		ArrayList<ArrayList<Course>> transcriptList = new ArrayList<ArrayList<Course>>();
		ArrayList<Course> transcript = new ArrayList<Course>();
		boolean first = true;
		String[] splitData;
		String line;
		Course course;
		ArrayList<String> flags;
		
		for (int i = 0; i < filePaths.size(); i++) {
			transcript = new Transcript();
			try (Scanner scanner = new Scanner(new File(filePaths.get(i)))) {
				while (scanner.hasNextLine()) {
					if (!first) {
						line = scanner.nextLine();
						splitData = line.split(",");
						course = new Course(splitData[2], splitData[0], splitData[1], splitData[5], splitData[4]);
						
						if (splitData.length > 6) {
							flags = new ArrayList<String>();
							for (int j = 5; j < splitData.length; j++) {
								flags.add(splitData[j]);
							}
							course.setAdditionalTags(flags);
						}
						
						transcript.add(course);
					}
				}
			} catch (FileNotFoundException e) {
                e.printStackTrace();
            }
			first = false;
			transcriptList.add(transcript);
			
		} 
		return new Transcript(transcriptList);
	}

	//Authors: Alex Benton	
	public DistributionSchema readSchema(String filePath) throws IOException {
		DistributionSchema schema = new DistributionSchema();
		Workbook workbook = null;
		try {
			FileInputStream f = new FileInputStream(filePath);
			workbook = new XSSFWorkbook(f);
			Sheet sheet = workbook.getSheetAt(1);
			Iterator<Row> row = sheet.iterator();
			Row curr;
			while (row.hasNext()) {
				curr = row.next();
				Iterator<Cell> cells = curr.iterator();
				Bin bin = new Bin(cells.next().getStringCellValue());
				while(cells.hasNext()) {
					bin.addValue(cells.next().getStringCellValue());
				}
				schema.addBin(bin);
			}
		} catch	(IllegalArgumentException e) {
			System.out.println("Missing schema sheet: " + e.getMessage());
		} catch (IOException e) {
			System.out.println("Error parsing schema: " + e.getMessage());
		} finally {
			workbook.close();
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
}