package team17.sta.model;

import java.util.ArrayList;
import java.util.Objects;
//Authors: Daniel Ogunrinde, Judah Dairo, Alex Benton
public class Course {
	private String courseNum;
	private String term;
	private String campus;
	private double creditHour;
	private ArrayList<String> additionalTags;
	private String gradeLetter;
	private String courseTitle;

	//Author Judah Dairo
	public Course(String courseNum, String term, String campus, String title, double creditHour, String gradeLetter) {
		this.courseNum = courseNum;
		this.term = term;
		this.campus = campus;
		this.courseTitle = title;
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

	public String getCourseNum() {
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
	
	public String getCourseTitle() {
		return courseTitle;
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

	//Author Daniel, Alex
	@Override
	public String toString() {
		String tagsList = "";
		for (String tag : additionalTags) {
			tagsList = tagsList + " | " + tag;
		}
		return String.format("%-7s | %-2s | %-9s | %-30s | %-3s | %.1f%s", 
				term, campus, courseNum, courseTitle, gradeLetter, creditHour, tagsList);
	}
	
	

}
