package team17.sta.dataaccess;
import java.util.ArrayList;
import java.util.Scanner;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import team17.sta.model.Course;
import team17.sta.model.Transcript;
import team17.sta.model.TranscriptReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;

//Authors: Alex Benton, Charlie Clayman, Daniel Ogunrinde
public class CSVTranscriptReader implements TranscriptReader{	
		private final int TRANSCRIPT_ROW_LENGTH = 6;
	
	//Authors: Charlie Clayman, Alex Benton
	public ArrayList<Transcript> readTranscriptsOld(File[] filePaths) {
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
						course = new Course(splitData[2], splitData[0], splitData[1], splitData[3], Double.parseDouble(splitData[5]), splitData[4]);
						
						if (splitData.length > TRANSCRIPT_ROW_LENGTH) {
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
	
	//Authors: Charlie Clayman
	private String[] readLine(String line) {
		String[] data = new String[TRANSCRIPT_ROW_LENGTH];
		boolean isInQuotes = false;
		String currentData;
		char currentChar;
		
		for (int i = 0; i < line.length(); i++) {
			currentChar = line.charAt(i);
			
		}
	}
	
	//Author: Daniel Ogunrinde
	//created an updated file reader based on previous version
	//this method fixes the infinite loop issue in the the previous method
	//in addition, this method fixes the bug with the comma sperated values 
	//when a course has a comma in between
	//Note: this fix uses the csv commons librabry
    public ArrayList<Transcript> readTranscripts(File[] filePaths) {
        ArrayList<Transcript> transcriptList = new ArrayList<>();

        for (File filePath : filePaths) {
            ArrayList<Course> courseList = new ArrayList<>();

            try (Reader reader = new FileReader(filePath)) {
                
                @SuppressWarnings("deprecation")
				CSVFormat format = CSVFormat.Builder.create()
                                         .setDelimiter(',')
                                         .setQuote('"')
                                         .setIgnoreEmptyLines(true)
                                         .setSkipHeaderRecord(true)
                                         .build();

                CSVParser parser = format.parse(reader);
            	boolean first = true;
                for (CSVRecord record : parser) {
                	//skipping header because .setSkipHeaderRecord(true) does not always work
                    if(first) {
                    	first = false;
                    	continue;
                    }
                    try {
                        String courseID = record.get(2);
                        String section = record.get(0);
                        String term = record.get(1);
                        String title = record.get(3);
                        double creditHours = Double.parseDouble(record.get(5)); 
                        String gradeLetter = record.get(4);

                        Course course = new Course(courseID, section, term, title, creditHours, gradeLetter);
                        if (record.size() > 6) {
                            ArrayList<String> flags = new ArrayList<>();
                            for (int j = 6; j < record.size(); j++) {
                                flags.add(record.get(j).trim()); 
                            }
                            course.setAdditionalTags(flags);
                        }
                        
                        courseList.add(course);                        
                    } catch (NumberFormatException e) {
                    	System.out.println("=======>" + record.get(5) + ": No " + record.getRecordNumber());
                        e.printStackTrace();
                    }
                }
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            } catch (IOException e) {
                e.printStackTrace(); 
            }
            
            Transcript transcript = new Transcript(courseList);
            transcriptList.add(transcript);
        }
        return transcriptList;
    }
}