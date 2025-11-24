package team17.sta.ui.viewmodels;

import java.io.File;
import java.util.List;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import team17.sta.model.TranscriptService;

//Author - Daniel Ogunrinde
public class ViewModel {
    private final StringProperty transcriptFileName = new SimpleStringProperty("No file selected");
    private final StringProperty configFileName = new SimpleStringProperty("No file selected");
	
    private final TranscriptService transcriptService;

    public ViewModel(TranscriptService transcriptService) {
        this.transcriptService = transcriptService;
    }
	
    //builder will call this method
    public void setTranscriptFiles(List<File> files) {

        if (files != null && !files.isEmpty()) {
            if (files.size() == 1) {
                this.transcriptFileName.set(files.get(0).getName());
            } else {
                this.transcriptFileName.set(files.size() + " files selected");
            }

            File[] fileArray = files.toArray(new File[0]);
            transcriptService.updateTranscriptFiles(fileArray);
        }
    }
    
    public void setConfigFiles(List<File> files) {

        if (files != null && !files.isEmpty()) {
            if (files.size() == 1) {
                this.configFileName.set(files.get(0).getName());
            } else {
                this.configFileName.set(files.size() + " files selected");
            }

            //File[] fileArray = files.toArray(new File[0]);
            //fix config logic here
        }
    }
    
    public StringProperty transcriptFileNameProperty() {
        return transcriptFileName;
    }

    public StringProperty configFileNameProperty() {
        return configFileName;
    }
	

}