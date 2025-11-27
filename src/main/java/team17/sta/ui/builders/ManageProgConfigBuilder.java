package team17.sta.ui.builders;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.util.Builder;
import javafx.scene.control.TextField;

public class ManageProgConfigBuilder implements Builder<Region>{
	@Override
	public Region build() {
		HBox currentConfigRow = new HBox(10, currentConfigLabel(), currentConfigField());
        currentConfigRow.setAlignment(Pos.CENTER_LEFT);
        
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(5);
		
		private Node titleLabel() {
	        return new Label("Manage Program Configuration");
	    }
		
		private Node currentConfigLabel() {
	        return new Label("Current Config:");
	    }
		
		private Node currentConfigField() {
	        TextField text = new TextField();
	        text.setEditable(false);
	        text.setPrefColumnCount(25);
	        text.setText("No config selected");
	        return text;
	    }
		
		private Node configHeaderLabel() {
	        return new Label("Program");
	    }
		
		private Node configListView() {
	        ListView<String> list = new ListView<>();
	        list.setStyle("-fx-font-family: 'Courier New';");
	        list.setPrefHeight(200);
	        return list;
	    }
		
		private Node courseLabel() {
	        return new Label("Course Number");
	    }

	    private Node areaLabel() {
	        return new Label("Area");
	    }

	    private Node noteLabel() {
	        return new Label("Replacement(If Any)");
	    }
	    
	    private Node addButton() {
	        Button b = new Button("Add");
	        // ...
	        return b;
	    }

	    private Node removeButton() {
	        Button b = new Button("Remove");
	        // ...
	        return b;
	    }

	    private Node saveButton() {
	        Button b = new Button("Save");
	        // ...
	        return b;
	    }

	    private Node saveAsButton() {
	        Button b = new Button("Save As");
	        // ...
	        return b;
	    }
}
