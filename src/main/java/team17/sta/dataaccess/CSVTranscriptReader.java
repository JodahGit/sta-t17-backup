package team17.sta.dataaccess;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Optional;
import java.util.Scanner;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import team17.sta.model.Course;
import team17.sta.model.Transcript;
import team17.sta.model.TranscriptReader;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import java.io.FileInputStream;
import java.io.File;
import java.io.FileNotFoundException;

//Authors: Alex Benton, Charlie Clayman
public class CSVTranscriptReader implements TranscriptReader{	
		
	//Authors: Charlie Clayman, Alex Benton
	public ArrayList<Transcript> readTranscripts(File[] filePaths) {
		ArrayList<Transcript> transcriptList = new ArrayList<>();
		ArrayList<Course> courseList = new ArrayList<Course>();
		boolean first = true;
		String[] splitData;
		String line;
		Course course;
		ArrayList<String> flags;
		
		for (int i = 0; i < filePaths.length; i++) {
			try (Scanner scanner = new Scanner(filePaths[i])) {
				while (scanner.hasNextLine()) {
					if (!first) {
						line = scanner.nextLine();
						splitData = line.split(",");
						course = new Course(splitData[2], splitData[0], splitData[1], Double.parseDouble(splitData[5]), splitData[4]);
						
						if (splitData.length > 6) {
							flags = new ArrayList<String>();
							for (int j = 5; j < splitData.length; j++) {
								flags.add(splitData[j]);
							}
							course.setAdditionalTags(flags);
						}
						
						courseList.add(course);
					}
				}
			} catch (FileNotFoundException e) {
                e.printStackTrace();
            }
			first = false;
			Transcript transcript = new Transcript(courseList);
			transcriptList.add(transcript);
		} 
		return transcriptList;
	}
}