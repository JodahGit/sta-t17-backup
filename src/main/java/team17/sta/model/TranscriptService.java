package team17.sta.model;

import java.io.File;
import java.util.ArrayList;

//Authors- Daniel, Alex, Charlie, Judah
public class TranscriptService {
	
	private ArrayList<Transcript> transcriptList;
	
	public TranscriptService(File[] filepaths, TranscriptReader tr) {
		transcriptList = tr.readTranscripts(filepaths);
	}

	public ArrayList<Transcript> getTranscriptList() {
		return transcriptList;
	}
	

}
