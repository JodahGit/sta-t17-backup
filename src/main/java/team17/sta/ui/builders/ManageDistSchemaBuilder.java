package team17.sta.ui.builders;

import java.awt.TextField;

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
import javafx.stage.FileChooser;
import javafx.util.Builder;

public class ManageDistSchemaBuilder implements Builder<Region>{
	@Override
	public Region build() {
		HBox currentSchemaRow = new HBox(10, currentSchemaLabel(), currentSchemaField());
		currentSchemaRow.setAlignment(Pos.CENTER_LEFT);
		 
		GridPane grid = new GridPane();
		grid.setHgap(10);
		grid.setVgap(5);
		
		grid.add(levelHeaderLabel(), 0, 0);
		grid.add(nameHeaderLabel(), 0, 0);
		grid.add(gradesHeaderLabel(), 0, 0);
				
	}
	
	private Node currentSchemaLabel() {
        return new Label("Current Schema:");
    }
	
	private Node currentSchemaField() {
		TextField textF = new TextField();
		textF.setEditable(false);
		textF.setPrefColumnCount(25);
		textF.setText("No schema selected");
		return textF; 
	}
	
	private Node levelHeaderLabel() {
        return new Label("Level");
    }
	
	private Node nameHeaderLabel() {
        return new Label("Name");
    }

    private Node gradesHeaderLabel() {
        return new Label("Grades");
    }
}
