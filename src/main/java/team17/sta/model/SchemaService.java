package team17.sta.model;

import java.io.File;
//Authors: Alex B., Judah D., Charlie C., Daniel O.
public class SchemaService {
	private DistributionSchema schema;
	
	public SchemaService(File filePath, SchemaReader sr) {
		schema = sr.readSchema(filePath);
	}
	
	public DistributionSchema getSchema() {
		return schema;
	}
}
