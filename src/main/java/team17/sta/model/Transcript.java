package team17.sta.model;
import java.util.ArrayList;

public class Transcript {
	private ArrayList<Course> courses;
	
	public Transcript(ArrayList<Course> coursesIn) {
		courses = coursesIn;
	}
	
	public Transcript() {
		courses = new ArrayList<Course>();
	}
	
	public Course getCourses() {
		return courses;
	}
	
	public void add(Course course) {
		courses.add(course);
	}
}