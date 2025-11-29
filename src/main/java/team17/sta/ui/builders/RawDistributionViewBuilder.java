package team17.sta.ui.builders;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.util.Builder;


public class RawDistributionViewBuilder implements Builder<Region>{
	@Override
    public Region build() {
		VBox root = new VBox(15, titleLabel(), cohortProgramSection(), rawDistributionList(), buttonRow(), infoLabel());
		root.setPadding(new Insets(20));
		return root;
    }
	
	private Node titleLabel() {
        return new Label("Course Grade Distributions [RAW]");
    }
	
	private Node cohortProgramSection() {
        VBox result = new VBox(5,
                cohortRow(),
                programRow()
        );
        result.setAlignment(Pos.CENTER_LEFT);
        return result;
    }
	
	private Node cohortRow() {
        Label cohortLabel = new Label("Cohort / Year:");
        Label cohortValue = new Label("empty");  // TO CHANGE

        HBox result = new HBox(5, cohortLabel, cohortValue);
        result.setAlignment(Pos.CENTER_LEFT);
        return result;
    }
	
	private Node programRow() {
        Label programLabel = new Label("Program:");
        Label programValue = new Label("empty"); // TO CHANGE

        HBox result = new HBox(5, programLabel, programValue);
        result.setAlignment(Pos.CENTER_LEFT);
        return result;
    }
	
	private Node rawDistributionList() {
        ListView<String> dataList = new ListView<>();
        dataList.setStyle("-fx-font-family: 'Courier New';");
        HBox.setHgrow(dataList, Priority.ALWAYS);
        // Add items later
        return dataList;
    }
	
	private Node buttonRow() {
        Button exportButton = new Button("Export to Excel");
        Button homeButton   = new Button("HomePage");

        exportButton.setMaxWidth(Double.MAX_VALUE);
        homeButton.setMaxWidth(Double.MAX_VALUE);
        HBox.setHgrow(exportButton, Priority.ALWAYS);
        HBox.setHgrow(homeButton, Priority.ALWAYS);

        HBox result = new HBox(20, exportButton, homeButton);
        result.setAlignment(Pos.CENTER_LEFT);
        return result;
    }
	
	private Node infoLabel() {
        return new Label("INFO: ");
    }
}
