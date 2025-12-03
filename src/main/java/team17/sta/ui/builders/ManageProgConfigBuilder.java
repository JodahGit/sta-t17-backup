package team17.sta.ui.builders;

import java.io.File;                      
import javafx.stage.FileChooser;          
import javafx.stage.FileChooser.ExtensionFilter;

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
import javafx.util.Builder;
import team17.sta.ui.viewmodels.ViewModel;
import javafx.scene.control.TextField;

//Contributing Authors: Judah Dairo
public class ManageProgConfigBuilder implements Builder<Region>{
	
	private ViewModel viewModel;
	
	public ManageProgConfigBuilder(ViewModel viewModel) {
		this.viewModel = viewModel;
	}
	
	//Contributing Authors: Judah Dairo
	@Override
	public Region build() {
		HBox currentConfigRow = new HBox(10, currentConfigLabel(), currentConfigField());
        currentConfigRow.setAlignment(Pos.CENTER_LEFT);
        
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
        
        grid.add(configHeaderLabel(), 0, 0);
        
        Node configList = configListView();
        GridPane.setColumnSpan(configList, 4);
        grid.add(configList, 0, 1);
        
        
        GridPane.setHgrow(indexValue(), Priority.ALWAYS);
        GridPane.setHgrow(infoValue(),   Priority.ALWAYS);
        
        grid.add(indexLabel(), 0, 2);
        grid.add(indexValue(), 1, 2);

        grid.add(infoLabel(), 2, 2);
        grid.add(infoValue(), 3, 2);

        
        HBox buttonsRow = new HBox(10,
                updateButton(),
                saveButton()
        );
        buttonsRow.setAlignment(Pos.CENTER);
        
        VBox root = new VBox(20,
                currentConfigRow,
                grid,
                buttonsRow
        );
        root.setPadding(new Insets(20));
        return root;
        
	}
	
	//Contributing Authors: Judah Dairo
	private Node currentConfigLabel() {
        return new Label("Current Config:");
    }
	
	//Contributing Authors: Judah Dairo
	private Node currentConfigField() {
        TextField text = new TextField();
        text.setEditable(false);
        text.setPrefColumnCount(25);
        text.textProperty().bind(viewModel.configFileNameProperty());
        return text;
    }
	
	//Contributing Authors: Judah Dairo
	private Node configHeaderLabel() {
        return new Label("Configuration");
    }
	
	//Contributing Authors: Judah Dairo
	private Node configListView() {
        ListView<String> list = new ListView<>();
        list.setStyle("-fx-font-family: 'Courier New';");

        list.setItems(viewModel.currConfigList());

        list.getSelectionModel().selectedIndexProperty().addListener(
	            (obs, oldIdx, newIdx) -> {
	                int idx = (newIdx == null) ? -1 : newIdx.intValue();

	                viewModel.selectedIndexConfig().set(idx);
	                viewModel.selectedItemConfig().set(list.getSelectionModel().getSelectedItem());
	            }
	    );
        
        list.setPrefHeight(120);
        list.setPrefWidth(400);
        return list;
    }
	
	//Contributing Authors: Judah Dairo
	private Node indexLabel() {
		return new Label("Row NO: ");
    }
	
	//Contributing Authors: Judah Dairo
	private Node indexValue() {
		Label l = new  Label("Empty");
		l.textProperty().bind(viewModel.selectedIndexConfig().asString("Selected row: %d"));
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
                viewModel.selectedItemConfig()
        );
        
        return result;
    }
   
    
    //Contributing Authors: Judah Dairo
    private Node updateButton() {
        Button b = new Button("Update");
        
        b.setOnAction(e -> {
            int idx = viewModel.selectedIndexConfig().get();
            String newText = viewModel.selectedItemConfig().get();

            if (idx >= 0 && idx < viewModel.currConfigList().size()) {
                viewModel.currConfigList().set(idx, newText);
            }
        });
        
        return b;
    }
    
    
  //Contributing Authors: Judah Dairo
    private Node saveButton() {
    	Button b = new Button("Save");
        b.setOnAction(evt -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Save Config File");                     
            fileChooser.setInitialFileName("Config.xlsx");             
            fileChooser.getExtensionFilters().addAll(new ExtensionFilter("Excel Files (*.xlsx)", "*.xlsx"));
            File file = fileChooser.showSaveDialog(b.getScene().getWindow());
            
            if (file != null) {                                            
                viewModel.saveConfig(file);                              
            }
        });
        
        return b;
    }
}
