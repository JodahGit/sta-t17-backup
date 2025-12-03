package main.java.team17.sta.model;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File; 
import java.util.ArrayList; 
import java.util.HashMap; 
	
import org.junit.jupiter.api.Test;

import team17.sta.dataaccess.ExcelConfigDistReader;
import team17.sta.model.AreaCalculator;
import team17.sta.model.ConfigService;
import team17.sta.model.ConfigurationData;
import team17.sta.model.ConfigurationReader;
import team17.sta.model.Course; 
import team17.sta.model.DistributionSchema; 
import team17.sta.model.SchemaReader; 
import team17.sta.model.SchemaService; 
import team17.sta.model.Transcript; 
import team17.sta.model.TranscriptReader; 
import team17.sta.model.TranscriptService; 

  
//Authors: Judah Dairo
class AreaCalculatorTest {

	@Test
    void usesConfigAreasWhenAvailable() {                             
        Course cs1   = new Course("CS2383",  "FA", "FR", "Test", 3.0, "A-");
        Course cs2   = new Course("CS2043",  "FA", "FR", "Test", 3.0, "A-");
        Course math1 = new Course("MATH1003","FA", "FR", "Test", 4.0, "B+");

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
        File dummyFile = new File("test.csv");
        File[] files = new File[] { dummyFile };

        TranscriptService ts = new TranscriptService(fakeTrans);
        ts.updateTranscriptFiles(files);

        DistributionSchema fakeSchema = new FakeDistributionSchema();
        SchemaReader fakeSchRead = new FakeSchemaReader(fakeSchema);

        SchemaService schSer = new SchemaService(fakeSchRead);
        File dummySchemaFile = new File("test.xlsx");
        schSer.updateSchemaFile(dummySchemaFile);

        ConfigurationReader cr = new FakeConfigurationReaderWithAreas(); 
        ConfigService cs = new ConfigService(cr);
        File dummyConfigFile = new File("test2.xlsx");
        cs.updateConfigFile(dummyConfigFile);

        HashMap<String, int[]> result = AreaCalculator.calculateAreaDistribution(ts, schSer, cs);
       
        int[] csArea   = result.get("CS-AREA");
        int[] mathArea = result.get("MATH-AREA");

        assertNotNull(csArea, "Expected key CS-AREA in result: " + result.keySet());
        assertNotNull(mathArea, "Expected key MATH-AREA in result: " + result.keySet());

        
        assertEquals(2, csArea[0]);  
        assertEquals(1, mathArea[0]); 

       
        assertEquals(2, csArea[2]);    
        assertEquals(1, mathArea[2]); 

       
        assertEquals(2, result.size(), "Expected exactly 2 areas when config defines them");
    }
	
	
	public static class FakeTranscriptReader implements TranscriptReader{
		private final ArrayList<Transcript> transcripts;
		FakeTranscriptReader(ArrayList<Transcript> transcripts){ 
			 this.transcripts = transcripts;
		}
		
		@Override 
		public ArrayList<Transcript> readTranscripts(File[] filePath){
			return transcripts;
		}
	}
	
	private static class FakeDistributionSchema extends DistributionSchema{
		@Override 
		public int getNumBins() {
			return 2;
		}
		
		@Override 
		public int findBin(String grade){
			if(grade == null) {
				return-1;
			}
			if (grade.startsWith("A") || grade.startsWith("B")){
                return 0; 
            } 
            return 1; 
		}
	}
	
	private static class FakeSchemaReader implements SchemaReader{ 
		private final DistributionSchema schema;
		FakeSchemaReader(DistributionSchema schema){ 
			this.schema = schema; 
	    }
	    @Override 
	    public DistributionSchema readSchema(File filePath){
	    	return schema;
	    }
	    @Override
        public HashMap<Integer, ArrayList<String>> getSchemaHash() {
            return new HashMap<>();
        }
	}
	
    
    private static class FakeConfigurationReaderWithAreas implements ConfigurationReader {
        @Override
        public ConfigurationData readConfig(File filePath) {
            HashMap<String, ArrayList<String>> replacements = new HashMap<>();
            HashMap<String, String> areas = new HashMap<>();

            // Map each course to a named area
            areas.put("CS2383",  "CS-AREA");
            areas.put("CS2043",  "CS-AREA");
            areas.put("MATH1003","MATH-AREA");

            return new ConfigurationData(replacements, areas);
        }

        @Override
        public HashMap<Integer, ArrayList<String>> getConfigHash() {
            return new HashMap<>();
        }
    }


}