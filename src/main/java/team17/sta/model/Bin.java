package team17.sta.model;

import java.util.ArrayList;
//Authors: Alex Benton
public class Bin {
	private ArrayList<String> values;
	private String title;
	
	public Bin(String title) {
		this.title = title;
	}
	
	public boolean addValue(String grade) {
		if (!values.contains(grade)) {
			values.add(grade);
			return true;
		} else {
			return false;
		}
	}
	
	public boolean isInBin(String grade) {
		if (values.contains(grade)) {
			return true;
		} else {
			return false;
		}
	}
	
	public String getBinTitle() {
		return title;
	}
}
