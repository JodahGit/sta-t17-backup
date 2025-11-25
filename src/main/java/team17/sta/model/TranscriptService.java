package team17.sta.model;

import java.io.File;
import java.util.ArrayList;

//Authors- Daniel, Alex, Charlie, Judah
public class TranscriptService {
	
	private ArrayList<Transcript> transcriptList;
	private TranscriptReader tReader;
	private File[] filepaths;
	
	public TranscriptService(TranscriptReader tr) {
		tReader = tr;
		transcriptList = null;
	}
	//Author Daniel
	//the sync method will get all the files currently(most recent) in the browse tab
	//and pass it to the transcript reader.
	public void syncTranscriptList() {
		//if(transcriptList!= null)return;
		transcriptList = tReader.readTranscripts(filepaths);
	}
	
	//Author Daniel
	//this method updates any time the user clicks on browse and select files.
	public void updateTranscriptFiles(File[] filepaths) {
		if(filepaths != null && filepaths.length > 0) {
			this.filepaths = filepaths;
			
			//the 2 lines below are only for quick debugging
			syncTranscriptList();
			tempTestTranscriptReader();
		}
	}
	
	//Author Daniel - any time you get transcript, this method will call
	//the sync method first.
	public ArrayList<Transcript> getTranscriptList() {
		syncTranscriptList();
		return transcriptList;
	}
	
	//Author Daniel - temp method to quick check if trancript reader works properly
	public void tempTestTranscriptReader() {
		for(Transcript t: transcriptList) {
			System.out.println("===========================================");
			for (int i = 0; i < t.getCourses().size(); i++) {
				System.out.println(t.getCourses().get(i).toString());
			}
		}
		
	}
	
	//Authors: Alex Benton
	public ArrayList<Course> getTranscriptAt(int i) {
		i -= 1;
		return transcriptList.get(i).getCourses();
	}
	
	//Authors: Alex Benton
	public int getNumTranscripts() {
		return transcriptList.size();
	}
	
	

}
