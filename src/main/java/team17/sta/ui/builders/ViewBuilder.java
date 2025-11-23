package team17.sta.ui.builders;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.util.Builder;
import team17.sta.ui.viewmodels.ViewModel;

public class ViewBuilder implements Builder<Region>{
	ViewModel viewModel;
	
	public ViewBuilder(ViewModel viewModel)	{	
		this.viewModel = viewModel;		
	}
	
	@Override
	public Region build() {
		


	}

	//Title
	public Node titleLabel() {
	    Label result = new Label("Student Transcript Analyser");
	    return result;
	}
	
	//Transcript Row
	public Node transcriptFileLabel() {
	    return new Label("Transcript file :");
	}
	
	public Node transcriptFileValue() {
	    Label result = new Label("transcripts_2024transcripts_2024.csv");
	    result.setStyle("-fx-font-family: 'Monospaced';");
	    return result;
	}
	
	public Node browseTranscriptButton() {
	    Button result = new Button("Browse");
	    return result;
	}
	
	//Config Row
	public Node programConfigLabel() {
	    return new Label("Program Configuration :");
	}
	
	public Node programConfigValue() {
	    Label result = new Label("config.xlsx");
	    result.setStyle("-fx-font-family: 'Monospaced';");
	    return result;
	}
	
	public Node browseConfigButton() {
	    Button result = new Button("Browse");
	    return result;
	}
	
	//Cohort Row
	public Node cohortLabel() {
	    return new Label("Cohort / Year");
	}
	
	public Node cohortComboBox() {
	    ComboBox<String> result = new ComboBox<>();
	    result.getItems().add("2025");
	    result.getSelectionModel().select("2025");
	    result.setMaxWidth(Double.MAX_VALUE);
	    return result;
	}
	
	

}