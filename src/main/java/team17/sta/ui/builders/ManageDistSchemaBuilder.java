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
				
	}
}
