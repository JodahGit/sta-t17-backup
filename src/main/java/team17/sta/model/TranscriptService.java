package team17.sta.model;

import java.io.File;
import java.util.ArrayList;

//Authors- Daniel, Alex, Charlie, Judah
public class TranscriptService {
	
	private ArrayList<Transcript> transcriptList;
	private TranscriptReader tReader;
	private File[] filepaths;
	
	public TranscriptService(TranscriptReader tr) {
		transcriptList = null;
	}
	//Author Daniel
	public void syncTranscriptList() {
		if(transcriptList != null) return;
		transcriptList = tReader.readTranscripts(filepaths);
		System.out.println(":" + transcriptList.size());
	}
	
	//Author Daniel
	public void updateTranscriptFiles(File[] filepaths) {
		if(filepaths != null && filepaths.length > 0) {
			this.filepaths = filepaths;
		}
	}
	
	public ArrayList<Transcript> getTranscriptList() {
		syncTranscriptList();
		return transcriptList;
	}
	
	

}
