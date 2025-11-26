package main.java.team17.sta.model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import team17.sta.model.Course; 

//Authors: Judah Dairo
class CourseTest {

	@Test
	void testGetter() {
		String courseNum = "CS2383"; 
        String term      = "FA"; 
        String campus    = "FR";
        String title = "Test";
        double credits   = 3.0; 
        String grade     = "A-";

        Course c = new Course(courseNum, term, campus,title, credits, grade); 
        assertEquals(courseNum, c.getCourseNum()); 
        assertEquals(term,      c.getTerm()); 
        assertEquals(campus,    c.getCampus()); 
        assertEquals(title,   c.getCourseTitle()); 
        assertEquals(credits,   c.getCreditHour()); 
        assertEquals(grade,     c.getGradeLetter()); 
	}

}
