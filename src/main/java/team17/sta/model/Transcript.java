package team17.sta.model;
import java.util.ArrayList;

public class Transcript {
	private ArrayList<Course> courses;
	
	public Transcript(ArrayList<Course> coursesIn) {
		courses = coursesIn;
	}
	
	public Course getCourseAt(int index) {
		return courses.get(index);
	}
}