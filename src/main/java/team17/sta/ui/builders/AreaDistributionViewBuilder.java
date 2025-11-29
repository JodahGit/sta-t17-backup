package team17.sta.ui.builders;

import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.util.Builder;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.geometry.Insets;
import javafx.geometry.Pos;

//Contributing Authors: Judah Dairo
public class AreaDistributionViewBuilder implements Builder<Region>{
	//Authors: Judah Dairo
	@Override
    public Region build() {
		VBox root = new VBox(15,titleLabel(), cohortProgramSection(), areaDistributionList(), buttonRow(), infoLabel());
		root.setPadding(new Insets(20));
		return root;
    }
	
	//Authors: Judah Dairo
	private Node titleLabel() {
		Label result = new Label("Course Grade Distributions [AREA]");
		return result;
	}
	
	//Authors: Judah Dairo
	private Node cohortProgramSection() {
        VBox result = new VBox(5,
                cohortRow(),
                programRow()
        );
        result.setAlignment(Pos.CENTER_LEFT);
        return result;
    }
	
	//Authors: Judah Dairo
	private Node cohortRow() {
        Label cohortLabel = new Label("Cohort / Year:");
        Label cohortValue = new Label("empty");  // TO CHANGE

        HBox result = new HBox(5, cohortLabel, cohortValue);
        result.setAlignment(Pos.CENTER_LEFT);
        return result;
    }
	
	//Authors: Judah Dairo
	private Node programRow() {
        Label programLabel = new Label("Program:");
        Label programValue = new Label("empty"); // TO CHANGE

        HBox result = new HBox(5, programLabel, programValue);
        result.setAlignment(Pos.CENTER_LEFT);
        return result;
    }
	
	//Authors: Judah Dairo
	private Node areaDistributionList() {
        ListView<String> dataList = new ListView<>();
        dataList.setStyle("-fx-font-family: 'Courier New';");
        HBox.setHgrow(dataList, Priority.ALWAYS);
        // Add items later
        return dataList;
    }
	
	//Authors: Judah Dairo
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
	
	//Authors: Judah Dairo
	private Node infoLabel() {
        return new Label("INFO: ");
    }
}
