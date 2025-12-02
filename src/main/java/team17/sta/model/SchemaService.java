package team17.sta.model;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
//Authors: Alex B., Judah D., Charlie C., Daniel O.
public class SchemaService {
	private File filepath;
	private SchemaReader sReader;
	private DistributionSchema schema;
	
	public SchemaService(SchemaReader sr) {
		this.sReader = sr;
		schema = null;
	}
	
	//Author Daniel
	//this method updates any time the user clicks on browse and select files.
	public void updateSchemaFile (File filepath) {
		if(filepath != null) {
			this.filepath = filepath;
			//the 2 lines below are only for quick debugging
			syncSchemaData();
			tempTestSchemaReader();
		}
	}
	
	//Author Daniel
	//the sync method will get the most recent file upload in the browse tab
	//and pass it to the schema reader.
	public void syncSchemaData() {
		schema = sReader.readSchema(filepath);
	}
	
	public DistributionSchema getSchema() {
		return schema;
	}
	
	public HashMap<Integer, ArrayList<String>> getSchemaHash(){
		return sReader.getSchemaHash();
	}
	
	
	//Author Daniel - temp method to quick check if config reader works properly
	public void tempTestSchemaReader() {
			System.out.println("Schema===========================================");
			System.out.println("Bins Size: " + schema.getNumBins());
			System.out.println("Bin for A: " + schema.findBin("A"));
			System.out.println("Bin for B: " + schema.findBin("B"));
			System.out.println("Bin for C: " + schema.findBin("C"));
			System.out.println("Bin for F: " + schema.findBin("F"));

	}
	
	//Authors: Alex Benton
	public String getTitles() {
		return schema.getTitles();
	}

}
