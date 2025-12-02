package team17.sta.ui.builders;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Slider;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.FileChooser.ExtensionFilter;
import javafx.util.Builder;
import team17.sta.model.Course;
import team17.sta.ui.viewmodels.ViewModel;

//Author - Oluwaseun Daniel Ogunrinde, Alex Benton
public class ViewBuilder implements Builder<Region>{
	ViewModel viewModel;
	
	public ViewBuilder(ViewModel viewModel)	{	
		this.viewModel = viewModel;
	}
	
	//Authors: Alex Benton, Daniel Ogunrinde
	@Override
	public Region build() {
		GridPane inputGrid = new GridPane();
		inputGrid.setHgap(10);
		inputGrid.setVgap(10);
		
		//Transcript Row
		inputGrid.add(transcriptFileLabel(), 0, 0);
		inputGrid.add(transcriptFileValue(), 1, 0);
		inputGrid.add(browseTranscriptButton(), 2, 0);
		
		//Config Row
		inputGrid.add(programConfigLabel(), 0, 1);
		inputGrid.add(programConfigValue(), 1, 1);
		inputGrid.add(browseConfigButton(), 2, 1);
		
		//Schema Row
		inputGrid.add(schemaConfigLabel(), 0, 2);
		inputGrid.add(schemaConfigValue(), 1, 2);
		inputGrid.add(browseSchemaButton(), 2, 2);
		
		//Cohortt Row
		/*inputGrid.add(cohortLabel(), 0, 3);
		inputGrid.add(cohortComboBox(), 1, 3);*/
		
		//Middle Section
		HBox viewButtons = new HBox(20, viewAreaDistButton(), viewRawDistButton(), distCheckBox());
		viewButtons.setAlignment(Pos.CENTER_LEFT);
		
		//Bottom Section
		HBox manageButtons = new HBox(10, getCohortStatsButton(), manageProgramConfigButton(), manageDistSchemaButton());
		manageButtons.setAlignment(Pos.CENTER_LEFT);
		
		VBox dataView = new VBox(10, infoLabel(), new StackPane(transcriptList(), distributionList()), tranSlider());
		dataView.setAlignment(Pos.CENTER);
		dataView.visibleProperty().bindBidirectional(viewModel.dataVisibilityProperty());
		
		VBox result = new VBox(20,
		    titleLabel(),
		    inputGrid, 
		    viewButtons, 
		    manageButtons,
		    dataView
		   );
		
		result.setPadding(new Insets(20));
		return result;
	}

	

	//Authors: Daniel
	public Node titleLabel() {
	    Label result = new Label("Student Transcript Analyser");
	    return result;
	}
	
	//Authors: Daniel
	public Node transcriptFileLabel() {
	    return new Label("Transcript files :");
	}
	
	//Authors: Daniel
	public Node transcriptFileValue() {
	    Label result = new Label("transcripts_2024");
	    result.setStyle("-fx-font-family: 'Monospaced';");
	    result.textProperty().bind(viewModel.transcriptFileNameProperty());
	    return result;
	}
	
	//Authors: Daniel
	public Node browseTranscriptButton() {
	    Button result = new Button("Browse");
	    result.setOnAction(evt-> {
	    	System.out.print("here");
	    	FileChooser fileChooser = new FileChooser();
	    	fileChooser.setTitle("Select Transcript Files");

	    	//update the files in the transcript service from model
	    	List<File> selectedFiles = fileChooser.showOpenMultipleDialog(result.getScene().getWindow());
	    	if(selectedFiles != null && !selectedFiles.isEmpty()) {
	    		viewModel.setTranscriptFiles(selectedFiles);
	    	}
	    });		
	    return result;
	}
	
	//Authors: Daniel
	public Node programConfigLabel() {
	    return new Label("Program Configuration :");
	}
	
	//Authors: Daniel
	public Node programConfigValue() {
	    Label result = new Label("config.xlsx");
	    result.setStyle("-fx-font-family: 'Monospaced';");
	    result.textProperty().bind(viewModel.configFileNameProperty());
	    return result;
	}
	
	//Authors: Daniel
	public Node browseConfigButton() {
	    Button result = new Button("Browse");
	    result.setOnAction(evt-> {
	    	System.out.print("here");
	    	FileChooser fileChooser = new FileChooser();
	    	fileChooser.setTitle("Select Config Files");

	    	List<File> selectedFiles = fileChooser.showOpenMultipleDialog(result.getScene().getWindow());
	    	if(selectedFiles != null && !selectedFiles.isEmpty()) {
	    		viewModel.setConfigFiles(selectedFiles);
	    	}
	    });		
	    return result;
	}
	
	//Authors: Daniel Ogunrinde
	public Node schemaConfigLabel() {
	    return new Label("Schema File :");
	}
	
	public Node schemaConfigValue() {
	    Label result = new Label("schema.xlsx");
	    result.setStyle("-fx-font-family: 'Monospaced';");
	    result.textProperty().bind(viewModel.schemaFileNameProperty());
	    return result;
	}
	
	public Node browseSchemaButton() {
	    Button result = new Button("Browse");
	    result.setOnAction(evt-> {
	    	FileChooser fileChooser = new FileChooser();
	    	fileChooser.setTitle("Select Schema File");

	    	List<File> selectedFiles = fileChooser.showOpenMultipleDialog(result.getScene().getWindow());
	    	if(selectedFiles != null && !selectedFiles.isEmpty()) {
	    		viewModel.setSchemaFiles(selectedFiles);
	    	}
	    });		
	    return result;
	}
	
	//Cohort Row
	/*public Node cohortLabel() {
	    return new Label("Cohort / Year");
	}
	
	//Authors: Daniel Ogunrinde
	public Node cohortComboBox() {
	    ComboBox<String> result = new ComboBox<>();
	    for(int i = 2025; i >= 1785; i--) {
	    	result.getItems().add(String.valueOf(i));	    	
	    }
	    result.getSelectionModel().select("2025");
	    result.setMaxWidth(Double.MAX_VALUE);
	    return result;
	}*/
	
	//Authors: Daniel Ogunrinde
	public Node viewAreaDistButton() {
	    Button result = new Button("View Area Distribution");
	    result.setMaxWidth(Double.MAX_VALUE);
	    HBox.setHgrow(result, Priority.ALWAYS);
	    result.disableProperty().bind(viewModel.canProceedProperty().not());
	    result.setOnAction(evt -> {
	    	if (viewModel.saveNewDistributionProperty().getValue()) {
	    		FileChooser fileChooser = new FileChooser();
	    		fileChooser.setTitle("Save Area Distribution");
	    		fileChooser.setInitialFileName("AreaDistribution.xlsx");
	    		fileChooser.getExtensionFilters().addAll(new ExtensionFilter("Excel Files (*.xlsx)", "*.xlsx"));
	    	 	File file = fileChooser.showSaveDialog(result.getScene().getWindow());
	    	 	viewModel.displayAreaDist(file);
	    	} else {
	    		viewModel.displayAreaDist();
	    	}});
	    return result;
	}
		
	
	//Authors: Alex Benton
	public Node distCheckBox() {
		CheckBox checkbox = new CheckBox("Save Distribution as New File?");
		checkbox.selectedProperty().bindBidirectional(viewModel.saveNewDistributionProperty());
		return checkbox;
	}
	
	//Authors: Daniel Ogunrinde, Alex Benton
	public Node viewRawDistButton() {
		Button result = new Button("View Raw Distribution");
	    result.setMaxWidth(Double.MAX_VALUE);
	    HBox.setHgrow(result, Priority.ALWAYS);
	    result.setOnAction(evt -> { 
	    	if (viewModel.saveNewDistributionProperty().getValue()) {
	    		FileChooser fileChooser = new FileChooser();
	    		fileChooser.setTitle("Save Raw Distribution");
	    		fileChooser.setInitialFileName("RawDistribution.xlsx");
	    		fileChooser.getExtensionFilters().addAll(new ExtensionFilter("Excel Files (*.xlsx)", "*.xlsx"));
	    	 	File file = fileChooser.showSaveDialog(result.getScene().getWindow());
	    	 	viewModel.displayDistribution(file);
	    	} else {
	    		viewModel.displayDistribution();
	    	}
	    });

	    result.disableProperty().bind(viewModel.canProceedProperty().not());

	    return result;
	}
		
	//Authors: Daniel
	public Node getCohortStatsButton() {
	    Button result = new Button("Get Cohort Stats");
	    result.setMaxWidth(Double.MAX_VALUE);
	    result.setPrefWidth(0);
	    HBox.setHgrow(result, Priority.ALWAYS);
	    result.setOnAction(evt-> {
	    	viewModel.openCohortGUI();	    	
	    });
	    result.disableProperty().bind(viewModel.canProceedProperty().not());

	    return result;
	}
	
	//Authors: Daniel
	public Node manageProgramConfigButton() {
	    Button result = new Button("Manage Program Config");
	    result.setMaxWidth(Double.MAX_VALUE);
	    result.setPrefWidth(0);
	    HBox.setHgrow(result, Priority.ALWAYS);
	    result.setOnAction(evt-> {
	    	viewModel.openManageConfigGUI();	    	
	    });
	    result.disableProperty().bind(viewModel.canProceedProperty().not());

	    return result;
	}
	
	//Authors: Daniel Ogunrinde
	public Node manageDistSchemaButton() {
	    Button result = new Button("Manage Distribution Schema");
	    result.setMaxWidth(Double.MAX_VALUE);
	    result.setPrefWidth(0);
	    HBox.setHgrow(result, Priority.ALWAYS);
	    result.setOnAction(evt-> {
	    	viewModel.openManageDistributionGUI();	    	
	    });
	    result.disableProperty().bind(viewModel.canProceedProperty().not());

	    return result;
	}
		
	//Authors: Daniel, Alex
	public Node infoLabel() {
	    Label result = new Label();
	    result.textProperty().bind(viewModel.dataLabelProperty());
	    return result;
	}
	
	//Authors: Alex Benton
	public Node transcriptList() {
		ListView<Course> dataList = new ListView<Course>(viewModel.currentTranscript());
		dataList.visibleProperty().bindBidirectional(viewModel.transcriptVisibilityProperty());
		dataList.visibleProperty().addListener((observ, old, newVal) -> {
			if (newVal) {
				dataList.toFront();
			} else {
				dataList.toBack();
			}});
		dataList.setStyle("-fx-font-family: 'Courier New';");
		return dataList;
	}
	
	
	//Authors: Alex Benton
	public Node distributionList() {
		ListView<String> dataList = new ListView<String>(viewModel.currentDistribution());
		dataList.visibleProperty().bindBidirectional(viewModel.distributionVisibilityProperty());
		dataList.visibleProperty().addListener((observ, old, newVal) -> {
			if (newVal) {
				dataList.toFront();
			} else {
				dataList.toBack();
			}});
		dataList.setStyle("-fx-font-family: 'Courier New';");
		return dataList;
	}
	
	
	//Authors: Alex Benton
	public Node tranSlider() {
		Slider slider = new Slider();
		slider.visibleProperty().bind(viewModel.transcriptVisibilityProperty());
		slider.maxProperty().bind(viewModel.numTranscriptsProperty());
		slider.setMin(1);
		slider.setSnapToTicks(true);
		slider.setMajorTickUnit(1);
		slider.setShowTickLabels(true);
		slider.setShowTickMarks(true);
		slider.setMinorTickCount(0);
		slider.valueProperty().addListener(new ChangeListener<Number>() {
				@Override 
				public void changed(ObservableValue<? extends Number> observable, Number old, Number newVal) {
					viewModel.getTranscript(newVal.intValue());
				}
			});
		return slider;
	}
	
}