package team17.sta.ui.builders;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.util.Builder;
import team17.sta.ui.viewmodels.ViewModel;
import javafx.scene.control.TextField;

//Contributing Authors: Judah Dairo, Daniel O
public class ManageDistSchemaBuilder implements Builder<Region>{
	
	private ViewModel viewModel;
	
	//Daniel.O
	public ManageDistSchemaBuilder(ViewModel viewModel)	{	
		this.viewModel = viewModel;
	}
	
	//Contributing Authors: Judah Dairo
	@Override
	public Region build() {
		HBox currentSchemaRow = new HBox(10, currentSchemaLabel(), currentSchemaField());
		currentSchemaRow.setAlignment(Pos.CENTER_LEFT);
		 
		GridPane grid = new GridPane();
		grid.setHgap(10);
		grid.setVgap(5);
		
		ColumnConstraints col0 = new ColumnConstraints();    
        ColumnConstraints col1 = new ColumnConstraints();    
        ColumnConstraints col2 = new ColumnConstraints();
        ColumnConstraints col3 = new ColumnConstraints();
        
        col1.setHgrow(Priority.ALWAYS);
        col3.setHgrow(Priority.ALWAYS);
        grid.getColumnConstraints().addAll(col0, col1, col2, col3);
		
		grid.add(levelHeaderLabel(), 0, 0);
		
		//CHANGING TO SHOW LIST INSTEAD
		Node schemaList= schemaListView();
		GridPane.setColumnSpan(schemaList, 4);
		//grid.add(schemaList, 0, 1);
		grid.add(schemaDisplay(), 0, 1);
		
		
		
		TextField nameField   = new TextField();
        TextField gradesField = new TextField();
		
        
		GridPane.setHgrow(nameField,   Priority.ALWAYS);
        GridPane.setHgrow(gradesField, Priority.ALWAYS);
        
        grid.add(nameHeaderLabel(), 0, 2);
        grid.add(nameField, 1, 2);
        grid.add(gradesHeaderLabel(), 2, 2);
        grid.add(gradesField, 3, 2);
        
        
        HBox buttonsRow = new HBox(10, addButton(), removeButton(), saveButton(), saveAsButton());
        buttonsRow.setAlignment(Pos.CENTER);
        
        VBox result = new VBox(20,
                titleLabel(),
                currentSchemaRow,
                grid,
                buttonsRow
        );
        result.setPadding(new Insets(20));
        return result;
				
	}
	//Daniel
	private Node schemaDisplay() {
		VBox result = new VBox(8);
		HashMap<Integer, ArrayList<String>> out= viewModel.displaySchema();
		
		for(Integer key: out.keySet()) {
			System.out.println(key);
			result.getChildren().add(row(key, out.get(key)));
		}
		
		return result;
	}
	

	
	//Contributing Authors: Judah Dairo
	private Node titleLabel() {
        return new Label("Manage Distribution Schema");
    }
	
	//Contributing Authors: Judah Dairo
	public Node row(int rowNo, ArrayList<String> values){
		Label l = new Label();
		String formatted = String.join(", " , values);
		l.setText(rowNo + ". " + formatted);
		return l;
	}
	
	//Contributing Authors: Judah Dairo
	private Node currentSchemaLabel() {
        return new Label("Current Schema:");
    }
	
	//Contributing Authors: Judah Dairo
	private Node currentSchemaField() {
		TextField textF = new TextField();
		textF.setEditable(false);
		textF.setPrefColumnCount(25);
		//textF.setText("No schema selected");
		textF.textProperty().bind(viewModel.schemaFileNameProperty());
		return textF; 
	}
	
	//Contributing Authors: Judah Dairo
	private Node levelHeaderLabel() {
        return new Label("Level");
    }
	
	//Contributing Authors: Judah Dairo
	private Node nameHeaderLabel() {
        return new Label("Name");
    }
	
	//Contributing Authors: Judah Dairo
    private Node gradesHeaderLabel() {
        return new Label("Grades");
    }
    
    private Node schemaListView() {
    	ListView<String> list = new ListView<>();
    	list.setStyle("-fx-font-family: 'Courier New';");
        list.setPrefHeight(180);

        return list;
    }
    
    //Contributing Authors: Judah Dairo
    private Node addButton() {
        Button b = new Button("Add");
        // ...
        return b;
    }
    
    //Contributing Authors: Judah Dairo
    private Node removeButton() {
        Button b = new Button("Remove");
        // ...
        return b;
    }
    
    //Contributing Authors: Judah Dairo
    private Node saveButton() {
        Button b = new Button("Save");
        // ...
        return b;
    }
    
    //Contributing Authors: Judah Dairo
    private Node saveAsButton() {
        Button b = new Button("Save As");
        // ...
        return b;
    }
}
