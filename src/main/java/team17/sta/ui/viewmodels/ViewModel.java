package team17.sta.ui.viewmodels;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import team17.sta.model.AllTranscripts;

public class ViewModel {
	private final AllTranscripts transcripts;
	private final StringProperty filePath;
	private final ObservableList<String> files;
	
	public ViewModel(AllTranscripts transcripts) {
		this.transcripts = transcripts;
		this.filePath = new SimpleStringProperty("");
		this.files = FXCollections.observableArrayList();
	}
	
	public StringProperty filePathProperty() {
		return filePath;
	}
	
	public ObservableList<String> getFiles(){
		return files;
	}
	
	public void getFolder() {
		
	}
}