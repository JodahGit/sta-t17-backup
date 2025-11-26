package team17.sta.ui.builders;


import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.util.Builder;
import javafx.scene.control.TextField;


public class ManageDistSchemaBuilder implements Builder<Region>{
	@Override
	public Region build() {
		HBox currentSchemaRow = new HBox(10, currentSchemaLabel(), currentSchemaField());
		currentSchemaRow.setAlignment(Pos.CENTER_LEFT);
		 
		GridPane grid = new GridPane();
		grid.setHgap(10);
		grid.setVgap(10);
		
		ColumnConstraints col0 = new ColumnConstraints();    
        ColumnConstraints col1 = new ColumnConstraints();    
        ColumnConstraints col2 = new ColumnConstraints();   
        col1.setHgrow(Priority.ALWAYS);
        col2.setHgrow(Priority.ALWAYS);
        grid.getColumnConstraints().addAll(col0, col1, col2);
		
		grid.add(levelHeaderLabel(), 0, 0);
		grid.add(nameHeaderLabel(), 1, 0);
		grid.add(gradesHeaderLabel(), 2, 0);
		
		addSchemaRow(grid, 1);
        addSchemaRow(grid, 2);
        addSchemaRow(grid, 3);
        addSchemaRow(grid, 4);
        
        TextField nameField   = new TextField();
        TextField gradesField = new TextField();
        GridPane.setHgrow(nameField,   Priority.ALWAYS);
        GridPane.setHgrow(gradesField, Priority.ALWAYS);
        grid.add(nameField, 1, 1);
        grid.add(gradesField, 2, 1);
        
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        
        HBox buttonsRow = new HBox(10, spacer, addButton(), removeButton(), saveButton(), saveAsButton());
        buttonsRow.setAlignment(Pos.CENTER_RIGHT);
        
        VBox result = new VBox(20,
                titleLabel(),
                currentSchemaRow,
                grid,
                buttonsRow
        );
        result.setPadding(new Insets(20));
        return result;
				
	}
	
	private Node titleLabel() {
        return new Label("Manage Distribution Schema");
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
    
    private void addSchemaRow(GridPane grid, int rowI) {
        TextField levelField  = new TextField();
        grid.add(levelField, 0, rowI);	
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
