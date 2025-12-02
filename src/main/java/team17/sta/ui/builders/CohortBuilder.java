package team17.sta.ui.builders;

import java.util.ArrayList;

import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Region;
import javafx.util.Builder;
import team17.sta.model.CohortData;
import team17.sta.model.GetCorhortInfo;
import team17.sta.model.TranscriptService;
import team17.sta.ui.viewmodels.ViewModel;

//Authors: Charlie Clayman
public class CohortBuilder implements Builder<Region> {
	private final String STUDENTS_DEFAULT_TEXT = "Total Students: ";
	private final String COOP_DEFAULT_TEXT = "Total in CO-OP: ";
	private final String FREDERICTON_DEFAULT_TEXT = "Total Fredericton Starts: ";
	private final String SAINT_JOHN_DEFAULT_TEXT = "Total Saint John Starts: ";
	private final String SWE_DEFAULT_TEXT = "Total SWE Starts: ";
	private final String ENG_DEFAULT_TEXT = "Total ENG-1 Starts: ";
	private final String TITLE = "Cohort Stats";
	private TranscriptService transcriptService;
	
	//Authors: Charlie Clayman
	public CohortBuilder(ViewModel vm) {
		transcriptService = vm.getTranscriptService();
	}
	
	//Authors: Charlie Clayman
	@Override
	public Region build() {
		
		Label totalStudentsLabel = new Label(STUDENTS_DEFAULT_TEXT);
		Label totalCoopLabel = new Label(COOP_DEFAULT_TEXT);
		Label totalFrederictonLabel = new Label(FREDERICTON_DEFAULT_TEXT);
		Label totalSaintJohnLabel = new Label(SAINT_JOHN_DEFAULT_TEXT);
		Label totalSweLabel = new Label(SWE_DEFAULT_TEXT);
		Label totalEngLabel = new Label(ENG_DEFAULT_TEXT);
		Label title = new Label(TITLE);
		ArrayList<Integer> years = new ArrayList<Integer>();
		
		RadioButton optionAll = new RadioButton("ALL");
		RadioButton optionYear = new RadioButton("Started in:");
		
		ToggleGroup radioGroup = new ToggleGroup();
		optionAll.setToggleGroup(radioGroup);
		optionYear.setToggleGroup(radioGroup);
		optionAll.setSelected(true);
		
		ComboBox<String> yearSelector = new ComboBox<String>();
		
		GetCorhortInfo cohortInfoGetter = new GetCorhortInfo();
    	CohortData cohortData = cohortInfoGetter.getCohortData(transcriptService); 
		for (String year : cohortData.getYears()) {
			yearSelector.getItems().add(year);
			years.add(Integer.parseInt(year));
		}
		yearSelector.setPromptText("Select year");
		//Daniel-I added this so there is no error message when the value is null at start
		yearSelector.setValue("2019");
		
		Runnable updateDataType = () -> {
			boolean isAll = false;
			String currentYear = yearSelector.getValue();
            if (optionAll.isSelected()) {
            	isAll = true;
            } else if (optionYear.isSelected()) {
            	isAll = false;
            }
            
            if (isAll) {
            	totalStudentsLabel.setText(STUDENTS_DEFAULT_TEXT + Integer.toString(cohortData.getTotalStudents()));
            	totalCoopLabel.setText(COOP_DEFAULT_TEXT + Integer.toString(cohortData.getTotalCoop()));
            	totalFrederictonLabel.setText(FREDERICTON_DEFAULT_TEXT + Integer.toString(cohortData.getTotalFredericton()));
            	totalSaintJohnLabel.setText(SAINT_JOHN_DEFAULT_TEXT + Integer.toString(cohortData.getTotalSaintJohn()));
            	totalSweLabel.setText(SWE_DEFAULT_TEXT + Integer.toString(cohortData.getTotalSwe()));
            	totalEngLabel.setText(ENG_DEFAULT_TEXT + Integer.toString(cohortData.getTotalEng1()));
            } else {
            	totalStudentsLabel.setText(STUDENTS_DEFAULT_TEXT + Integer.toString(cohortData.getTotalStudents(currentYear)));
            	totalCoopLabel.setText(COOP_DEFAULT_TEXT + Integer.toString(cohortData.getTotalCoop(currentYear)));
            	totalFrederictonLabel.setText(FREDERICTON_DEFAULT_TEXT + Integer.toString(cohortData.getTotalFredericton(currentYear)));
            	totalSaintJohnLabel.setText(SAINT_JOHN_DEFAULT_TEXT + Integer.toString(cohortData.getTotalSaintJohn(currentYear)));
            	totalSweLabel.setText(SWE_DEFAULT_TEXT + Integer.toString(cohortData.getTotalSwe(currentYear)));
            	totalEngLabel.setText(ENG_DEFAULT_TEXT + Integer.toString(cohortData.getTotalEng1(currentYear)));
            }
        };
		
		radioGroup.selectedToggleProperty().addListener((a, b, c) -> updateDataType.run());
		yearSelector.setOnAction(e -> updateDataType.run());
		updateDataType.run();
		
		GridPane grid = new GridPane();
		grid.setHgap(10);
		grid.setVgap(5);
		grid.add(title, 0, 0);
		grid.add(optionAll, 0, 1);
		grid.add(optionYear, 1, 1);
		grid.add(yearSelector, 2, 1);
		grid.add(totalStudentsLabel, 0, 2);
		grid.add(totalCoopLabel, 0, 3);
		grid.add(totalFrederictonLabel, 2, 2);
		grid.add(totalSaintJohnLabel, 2, 3);
		grid.add(totalSweLabel, 0, 4);
		grid.add(totalEngLabel, 2, 4);
		
        return grid;
	}
	
	// Author: Charlie Clayman
	private int findLargestYear(ArrayList<Integer> years) {
		int largest = years.get(0);
		int temp;
		for (int i = 1; i < years.size(); i++) {
			temp = years.get(i);
			if (temp > largest) {
				largest = temp;
			}
		}
		return largest;
	}
}