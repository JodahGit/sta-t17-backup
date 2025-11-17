package main.java.team17.sta.model;

import java.util.ArrayList;
import java.util.Objects;
//Authors: Daniel Ogunrinde, Judah Dairo
public class Course {
	private int courseNum;
	private String term;
	private String campus;
	private double creditHour;
	private ArrayList<String> additionalTags;
	private String gradeLetter;

	//Author Judah Dairo
	public Course(int courseNum, String term, String campus, double creditHour, String gradeLetter) {
		this.courseNum = courseNum;
		this.term = term;
		this.campus = campus;
		this.creditHour = creditHour;
		this.gradeLetter = gradeLetter;
		additionalTags = new ArrayList<String>();
	}

	//Author Daniel Ogunrinde - getter and setters
	public ArrayList<String> getAdditionalTags() {
		return additionalTags;
	}

	public void setAdditionalTags(ArrayList<String> additionalTags) {
		this.additionalTags = additionalTags;
	}

	public int getCourseNum() {
		return courseNum;
	}

	public String getTerm() {
		return term;
	}

	public String getCampus() {
		return campus;
	}

	public double getCreditHour() {
		return creditHour;
	}

	public String getGradeLetter() {
		return gradeLetter;
	}
	
	//Author Judah Dairo- hashcode and equals
	@Override
	public int hashCode() {
		return Objects.hash(additionalTags, campus, courseNum, creditHour, term);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Course other = (Course) obj;
		return Objects.equals(additionalTags, other.additionalTags) && Objects.equals(campus, other.campus)
				&& courseNum == other.courseNum
				&& Double.doubleToLongBits(creditHour) == Double.doubleToLongBits(other.creditHour)
				&& Objects.equals(term, other.term);
		}
	
	

}
