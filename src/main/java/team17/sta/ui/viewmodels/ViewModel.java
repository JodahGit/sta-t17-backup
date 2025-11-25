package team17.sta.ui.viewmodels;

import java.io.File;
import java.util.List;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import team17.sta.model.ConfigService;
import team17.sta.model.TranscriptService;

//Author - Daniel Ogunrinde
public class ViewModel {
    private final StringProperty transcriptFileName = new SimpleStringProperty("No file selected");
    private final StringProperty configFileName = new SimpleStringProperty("No file selected");
	private final BooleanProperty dataVisibility = new SimpleBooleanProperty(false);
	private final BooleanProperty transcriptVisibility = new SimpleBooleanProperty(false);
	private final BooleanProperty distributionVisibility = new SimpleBooleanProperty(false);
    private final TranscriptService transcriptService;
    private final ConfigService configService;

    public ViewModel(TranscriptService transcriptService, ConfigService configService) {
        this.transcriptService = transcriptService;
		this.configService = configService;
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
    
    //builder will call this method
    public void setConfigFiles(List<File> files) {

        if (files != null && !files.isEmpty()) {
        	this.configFileName.set(files.get(0).getName());
            
            configService.updateConfigFile(files.get(0));
        }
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
	
}