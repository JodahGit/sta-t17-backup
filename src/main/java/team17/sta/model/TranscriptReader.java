package team17.sta.model;

import java.io.File;
import java.util.ArrayList;

//Authors: Alex Benton
public interface TranscriptReader {
	public ArrayList<Transcript> readTranscripts(File[] filePath);
}
