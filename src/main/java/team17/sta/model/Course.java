package main.java.team17.sta.model;

import java.util.ArrayList;
import java.util.Objects;
//Authors: Daniel Ogunrinde, Judah Dairo
public class Course {
	private int courseNum;
	private String term;
	private String campus;
	private double creditHour;
	
	//Author Judah Dairo
	public Course(int courseNum, String term, String campus, double creditHour) {
		this.courseNum = courseNum;
		this.term = term;
		this.campus = campus;
		this.creditHour = creditHour;
		additionalTags = new ArrayList<String>();
	}
	

}
