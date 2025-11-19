package main.java.team17.sta.model;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File; 
import java.util.ArrayList; 
import java.util.HashMap; 
import org.junit.jupiter.api.Test;

import team17.sta.model.Course; 

class AreaCalculatorTest {

	@Test
	void areaDistCountsGradesByPrefix() {
		Course cs1 = new Course("CS2383", "FA", "FR", 3.0, "A-"); 
        Course cs2 = new Course("CS2043", "FA", "FR", 3.0, "A-"); 
        Course math1 = new Course("MATH1003", "FA", "FR", 4.0, "B+"); 
        
        ArrayList<Course> t1Courses = new ArrayList<>();
        t1Courses.add(cs1);
        t1Courses.add(math1);
        Transcript t1 = new Transcript(t1Courses);
        
        ArrayList<Course> t2Courses = new ArrayList<>();
        t2Courses.add(cs2); 
        Transcript t2 = new Transcript(t2Courses); 
        
        ArrayList<Transcript> allTranscripts = new ArrayList<>();
        allTranscripts.add(t1); 
        allTranscripts.add(t2); 
        
        TranscriptReader fakeTrans = new FakeTranscriptReader(allTranscripts);
        TranscriptService ts = new TranscriptService(?, fakeTrans);
        
        
        DistributionSchema fakeSchema = new FakeDistributionSchema();
        SchemaReader fakeSchRead = new FakeSchemaReader(fakeSchema);
        SchemaService schSer = new SchemaService(?, fakeSchRead);
        
        HashMap<String, int[]> result = AreaCalculator.calculateAreaDistribution(ts, schSer);
        
        int[] csCount = result.get("CS*");
        int[] mathCount = result.get("MATH*");
        
        assertEquals(2, csCount[0]);
        assertEquals(1, mathCount[0]);
	}
	public static class FakeDistributionSchema extends DistributionSchema{
		
	}
	
	private static class FakeDistributionSchema extends DistributionSchema{
		
	}
	
	private static class FakeSchemaReader implements SchemaReader{ 
		
	}

}
