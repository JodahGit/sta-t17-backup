package team17.sta.ui.builders;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.util.Builder;
import team17.sta.model.CohortData;
import team17.sta.model.GetCorhortInfo;
import javafx.scene.control.TextField;

public class CohortBuilder implements Builder<Region> {
	@Override
	public Region build() {
		RadioButton optionAll = new RadioButton("ALL");
		RadioButton optionYear = new RadioButton("Started in:");
		
		ToggleGroup radioGroup = new ToggleGroup();
		optionAll.setToggleGroup(radioGroup);
		optionYear.setToggleGroup(radioGroup);
		
		ComboBox<String> yearSelector = new ComboBox<String>();
		
		GetCorhortInfo cohortInfoGetter = new GetCorhortInfo();
    	CohortData cohortData = cohortInfoGetter.getCohortData(); 
		for (String year : cohortData.getYears()) {
			yearSelector.getItems().add(year);
		}
		yearSelector.setPromptText("Select year");
	}
	
	private Node titleLabel() {
		return new Label("Cohort Stats");
	}
	
	private Node studentsLabel() {
		return new Label("Total Students: ");
	}
	
	private Node coopLabel() {
		return new Label("Total in CO-OP: ");
	}
	
	private Node frederictonLabel() {
		return new Label("Total Fredericton Starts: ");
	}
	
	private Node saintJohnLabel() {
		return new Label("Total Saint John Starts: ");
	}
	
	private Node sweLabel() {
		return new Label("Total SWE Starts: ");
	}
	
	private Node engLabel() {
		return new Label("Total ENG-1 Starts: ");
	}
}