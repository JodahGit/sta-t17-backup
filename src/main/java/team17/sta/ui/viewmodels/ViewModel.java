package team17.sta.ui.viewmodels;

import java.io.File;
import java.util.List;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import team17.sta.model.ConfigService;
import team17.sta.model.Course;
import team17.sta.model.SchemaService;
import team17.sta.model.TranscriptService;

//Author - Daniel Ogunrinde
public class ViewModel {
    private final StringProperty transcriptFileName = new SimpleStringProperty("No file selected");
    private final StringProperty configFileName = new SimpleStringProperty("No file selected");
	private final BooleanProperty dataVisibility = new SimpleBooleanProperty(false);
	private final BooleanProperty transcriptVisibility = new SimpleBooleanProperty(false);
	private final BooleanProperty distributionVisibility = new SimpleBooleanProperty(false);
    private final StringProperty schemaFileName = new SimpleStringProperty("No file selected");
    private final TranscriptService transcriptService;
    private final ConfigService configService;
    private final ObservableList<Course> currTranscript;
    private final StringProperty dataLabel = new SimpleStringProperty("Transcripts:");
    private final IntegerProperty numTranscripts = new SimpleIntegerProperty(1);
    private final SchemaService schemaService;


    public ViewModel(TranscriptService transcriptService, ConfigService configService, SchemaService schemaService) {
        this.transcriptService = transcriptService;
		this.configService = configService;
		currTranscript = FXCollections.observableArrayList();
		this.schemaService = schemaService;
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
            dataVisibility.set(true);
            distributionVisibility.set(false);
            dataLabel.set("Transcripts");
            currTranscript.setAll(transcriptService.getTranscriptAt(1));
            numTranscripts.set(transcriptService.getNumTranscripts());
            transcriptVisibility.set(true);
        }
        
    }
    
    //builder will call this method on each button click
    public void setConfigFiles(List<File> files) {

        if (files != null && !files.isEmpty()) {
        	this.configFileName.set(files.get(0).getName());
            
            configService.updateConfigFile(files.get(0));
        }
    }
    
    //builder will call this method on each button click
    public void setSchemaFiles(List<File> files) {
        if (files != null && !files.isEmpty()) {
        	this.schemaFileName.set(files.get(0).getName());
            schemaService.updateSchemaFile(files.get(0));
        }
    }
    
    public void saveRawDist() {
    	
    }
    
    public StringProperty transcriptFileNameProperty() {
        return transcriptFileName;
    }

    public StringProperty configFileNameProperty() {
        return configFileName;
    }

	public BooleanProperty dataVisibilityProperty() {
		return dataVisibility;
	}
	
	public BooleanProperty transcriptVisibilityProperty() {
		return transcriptVisibility;
	}
	
	public BooleanProperty distributionVisibilityProperty() {
		return distributionVisibility;
	}
	
	public ObservableList<Course> currentTranscript() {
		return currTranscript;
	}
	
	public StringProperty dataLabelProperty() {
		return dataLabel;
	}

	public IntegerProperty numTranscriptsProperty() {
		return numTranscripts;
	}

	public void getTranscript(int newVal) {
		currTranscript.setAll(transcriptService.getTranscriptAt(newVal));
	}
	
    public StringProperty schemaFileNameProperty() {
        return schemaFileName;
    }
}