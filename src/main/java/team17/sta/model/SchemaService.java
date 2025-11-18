package team17.sta.model;

import java.io.File;

public class SchemaService {
	private DistributionSchema schema;
	
	public SchemaService(File filePath, SchemaReader sr) {
		schema = sr.readSchema(filePath);
	}
	
	public DistributionSchema getSchema() {
		return schema;
	}
}
