package team17.sta.ui.builders;


import java.io.File;

import javafx.beans.binding.Bindings;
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
import javafx.stage.FileChooser;
import javafx.stage.FileChooser.ExtensionFilter;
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
		grid.add(schemaList, 0, 1);
				
		

        
		GridPane.setHgrow(indexValue(),   Priority.ALWAYS);
        GridPane.setHgrow(infoValue(), Priority.ALWAYS);
        
        grid.add(indexLabel(), 0, 2);
        grid.add(indexValue(), 1, 2);
        grid.add(infoLabel(), 2, 2);
        grid.add(infoValue(), 3, 2);
        
        
        HBox buttonsRow = new HBox(10, updateButton(), saveButton());
        buttonsRow.setAlignment(Pos.CENTER);
        
        VBox result = new VBox(20,
                currentSchemaRow,
                grid,
                buttonsRow
        );
        result.setPadding(new Insets(20));
        return result;
				
	}

	
	//Judah Dairo, Daniel Ogunrinde
	public Node schemaListView() {
        ListView<String> listView = new ListView<>();

        listView.setItems(viewModel.currSchemaList());

        listView.getSelectionModel().selectedIndexProperty().addListener(
	            (obs, oldIdx, newIdx) -> {
	                int idx = (newIdx == null) ? -1 : newIdx.intValue();

	                viewModel.selectedIndexSchema().set(idx);
	                viewModel.selectedItemSchema().set(listView.getSelectionModel().getSelectedItem());
	            }
	    );
        
        listView.setPrefHeight(120);
        listView.setPrefWidth(400);

        return listView;
    }

	
	//Contributing Authors: Judah Dairo
	private Node currentSchemaLabel() {
        return new Label("Current Schema:");
    }
	
	//Contributing Authors: Judah Dairo, Daniel O
	private Node currentSchemaField() {
		TextField textF = new TextField();
		textF.setEditable(false);
		textF.setPrefColumnCount(25);
		textF.textProperty().bind(viewModel.schemaFileNameProperty());
		return textF; 
	}
	
	//Contributing Authors: Judah Dairo
	private Node levelHeaderLabel() {
        return new Label("Level");
    }
	
	//Contributing Authors: Daniel
	private Node indexLabel() {
        return new Label("Row NO: ");
    }
	
	//author Daniel
	private Node indexValue() {
		Label l = new  Label("Empty");
		l.textProperty().bind(viewModel.selectedIndexSchema().asString("Selected level: %d"));
		return l;
	}
	
	//Contributing Authors: Judah Dairo
    private Node infoLabel() {
        return new Label("Info");
    }
    
    private Node infoValue() {
        TextField result = new TextField();
        Bindings.bindBidirectional(
        		result.textProperty(),
                viewModel.selectedItemSchema()
        );
        
        return result;
    }
    
    //Contributing Authors: Judah Dairo
    private Node updateButton() {
        Button b = new Button("Update");
        
        b.setOnAction(e -> {
            int idx = viewModel.selectedIndexSchema().get();
            String newText = viewModel.selectedItemSchema().get();

            //if a row is selected
            if (idx >= 0 && idx < viewModel.currSchemaList().size()) {
                viewModel.currSchemaList().set(idx, newText);
            }//logic to create a new row-I will update this if we have time at the end of project
            //else if (newText != null && !newText.isBlank()) {
            	//viewModel.currSchemaList().add(newText);
                //viewModel.selectedIndexSchema().set(viewModel.currSchemaList().size() - 1);
            //}
        });
        
        return b;
    }

    //Contributing Authors: Judah Dairo
    private Node saveButton() {
        Button b = new Button("Save");
        b.setOnAction(evt -> { 
    		FileChooser fileChooser = new FileChooser();
    		fileChooser.setTitle("Save Schema File");
    		fileChooser.setInitialFileName("Schema.xlsx");
    		fileChooser.getExtensionFilters().addAll(new ExtensionFilter("Excel Files (*.xlsx)", "*.xlsx"));
    	 	File file = fileChooser.showSaveDialog(b.getScene().getWindow());
    	 	viewModel.saveSchema(file);

	    });
        
        return b;
    }
    
    //Contributing Authors: Judah Dairo
    private Node saveAsButton() {
        Button b = new Button("Save As");
        return b;
    }
}
