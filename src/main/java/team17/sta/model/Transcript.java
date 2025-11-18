package team17.sta.model;
import java.util.ArrayList;

//Contributing Authors: Charlie Clayman
public class Transcript {
	private ArrayList<Course> courses;
	
	//Contributing Authors: Charlie Clayman
	public Transcript(ArrayList<Course> coursesIn) {
		courses = coursesIn;
	}
	
	//Contributing Authors: Charlie Clayman
	public ArrayList<Course> getCourses() {
		return courses;
	}
}
