package team17.sta.ui.viewmodels;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleIntegerProperty;
import org.apache.poi.ss.usermodel.Workbook;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.stage.Stage;
import team17.sta.model.AreaCalculator;
import team17.sta.model.CalculateRawDistribution;
import team17.sta.model.ConfigService;
import team17.sta.model.Course;
import team17.sta.model.DistWriter;
import team17.sta.model.SchemaService;
import team17.sta.model.TranscriptService;
import team17.sta.ui.builders.CohortBuilder;
import team17.sta.ui.builders.ManageDistSchemaBuilder;
import team17.sta.ui.builders.ManageProgConfigBuilder;

//Author - Daniel Ogunrinde, Alex Benton, Judah Dairo
public class ViewModel {
    private final StringProperty transcriptFileName = new SimpleStringProperty("No file selected");
    private final StringProperty configFileName = new SimpleStringProperty("No file selected");
	private final BooleanProperty dataVisibility = new SimpleBooleanProperty(false);
	private final BooleanProperty transcriptVisibility = new SimpleBooleanProperty(false);
	private final BooleanProperty distributionVisibility = new SimpleBooleanProperty(false);
	private final BooleanProperty saveNewDist = new SimpleBooleanProperty(false);
    private final StringProperty schemaFileName = new SimpleStringProperty("No file selected");
    private final TranscriptService transcriptService;
    private final ConfigService configService;
    private final ObservableList<Course> currTranscript;
    private final ObservableList<String> currSchemaList;
    private final ObservableList<String> currConfigList;
    private final ObservableList<String> currDist;
    private final StringProperty dataLabel = new SimpleStringProperty("Transcripts:");
    private final IntegerProperty numTranscripts = new SimpleIntegerProperty(1);
    private final BooleanProperty canProceedProperty = new SimpleBooleanProperty(false);
    private final SchemaService schemaService;
    private final DistWriter distWriter;
    private boolean transcriptsSelected = false;
    private boolean configSelected = false;
    private boolean schemaSelected = false;

    
    private final IntegerProperty selectedIndexSchema =  new SimpleIntegerProperty(-1);
    private final StringProperty selectedItemSchema = new SimpleStringProperty();
    private final IntegerProperty selectedIndexConfig = new SimpleIntegerProperty(-1);
    private final StringProperty selectedItemConfig = new SimpleStringProperty();
    

    
    //Author - Daniel Ogunrinde, 
    public ViewModel(TranscriptService transcriptService, ConfigService configService, SchemaService schemaService, DistWriter dw) {
        this.transcriptService = transcriptService;
		this.configService = configService;
		currTranscript = FXCollections.observableArrayList();
		currDist = FXCollections.observableArrayList();
		currSchemaList = FXCollections.observableArrayList();
		currConfigList = FXCollections.observableArrayList();
		this.schemaService = schemaService;
		this.distWriter = dw;
    }
	
    //Authors: Daniel Ogunrinde, Alex Benton
    public void setTranscriptFiles(List<File> files) {

        if (files != null && !files.isEmpty()) {
            if (files.size() == 1) {
                this.transcriptFileName.set(files.get(0).getName());
            } else {
                this.transcriptFileName.set(files.size() + " files selected");
            }

            File[] fileArray = files.toArray(new File[0]);
            transcriptService.updateTranscriptFiles(fileArray);
            dataVisibility.set(true);
            distributionVisibility.set(false);
            dataLabel.set("Transcripts");
            currTranscript.setAll(transcriptService.getTranscriptAt(1));
            numTranscripts.set(transcriptService.getNumTranscripts());
            transcriptVisibility.set(true);
            
            transcriptsSelected = true;
            setCanProceedProperty();

        }
        
    }
    
    //Author - Daniel Ogunrinde, 
    //builder will call this method on each button click
    public void setConfigFiles(List<File> files) {

        if (files != null && !files.isEmpty()) {
        	this.configFileName.set(files.get(0).getName());
            
            configService.updateConfigFile(files.get(0));
            configSelected = true;
            setCanProceedProperty();
            
            loadConfigHash();
            printHashMap(configService.getConfigHash());
        }
    }
    
    //builder will call this method on each button click
    public void setSchemaFiles(List<File> files) {
        if (files != null && !files.isEmpty()) {
        	this.schemaFileName.set(files.get(0).getName());
            schemaService.updateSchemaFile(files.get(0));
            schemaSelected  = true;
            setCanProceedProperty();
            loadSchemaHash();
            printHashMap(schemaService.getSchemaHash());
        }
    }
    /*
     *     
     *     
    //Author - Daniel Ogunrinde, 
    public void saveRawDist() {
		System.out.println("#########################################################");
		System.out.println("Called Save Dist");

    	HashMap<String, int[]> out =  CalculateRawDistribution.calculateRawDistribution(transcriptService, schemaService);
    	for(String key:out.keySet()) {
    		System.out.println(key + " =   \t" + Arrays.toString(out.get(key)));
    	}
    	
    	distWriter.writeRawDist(out);
    	
    }*/     
    
    public IntegerProperty selectedIndexSchema() {
        return selectedIndexSchema;
    }

    public StringProperty selectedItemSchema() {
        return selectedItemSchema;
    }
    
    public IntegerProperty selectedIndexConfig() {                
        return selectedIndexConfig;                               
    }
    
    public StringProperty selectedItemConfig() {                 
        return selectedItemConfig;                                
    }
    
    public StringProperty transcriptFileNameProperty() {
        return transcriptFileName;
    }

    public StringProperty configFileNameProperty() {
        return configFileName;
    }

	public BooleanProperty dataVisibilityProperty() {
		return dataVisibility;
	}
	
	public BooleanProperty transcriptVisibilityProperty() {
		return transcriptVisibility;
	}
	
	public BooleanProperty saveNewDistributionProperty() {
		return saveNewDist;
	}
	
	public BooleanProperty distributionVisibilityProperty() {
		return distributionVisibility;
	}
	
	public ObservableList<Course> currentTranscript() {
		return currTranscript;
	}
	
	public ObservableList<String> currSchemaList() {
		return currSchemaList;
	}
	
	public ObservableList<String> currConfigList() {             
        return currConfigList;                                   
    }
	
	public StringProperty dataLabelProperty() {
		return dataLabel;
	}

	public IntegerProperty numTranscriptsProperty() {
		return numTranscripts;
	}

	public void getTranscript(int newVal) {
		currTranscript.setAll(transcriptService.getTranscriptAt(newVal));
	}
	
    public StringProperty schemaFileNameProperty() {
        return schemaFileName;
    }
    
    public TranscriptService getTranscriptService() {
    	return transcriptService;
    }
    
    public BooleanProperty canProceedProperty() {
    	return canProceedProperty;
    }

    public void setCanProceedProperty() {
    	canProceedProperty.set(configSelected && transcriptsSelected && schemaSelected);
    }
    
    // Authors: Charlie Clayman
    public void displayAreaDist() {
		System.out.println("#########################################################");
		System.out.println("Called Save Dist");
		HashMap<String, int[]> areaDistribution = 
				AreaCalculator.calculateAreaDistribution(transcriptService, schemaService, configService);
		ArrayList<String> formattedDist = formatDist(areaDistribution);
		currDist.setAll(formattedDist);
		transcriptVisibility.set(false);
		distributionVisibility.set(true);
		dataLabel.set("Area Distribution:");
    }
    
 // Authors: Charlie Clayman, Alex Benton
    public void displayAreaDist(File file) {
		System.out.println("#########################################################");
		System.out.println("Called Save Dist");
		HashMap<String, int[]> areaDistribution = 
				AreaCalculator.calculateAreaDistribution(transcriptService, schemaService, configService);
		ArrayList<String> formattedDist = formatDist(areaDistribution);
		saveAreaDist(areaDistribution, file);
		currDist.setAll(formattedDist);
		transcriptVisibility.set(false);
		distributionVisibility.set(true);
		dataLabel.set("Area Distribution:");
    }

	//Authors: Alex Benton
	public void displayDistribution() {
		HashMap<String, int[]> distribution = CalculateRawDistribution.calculateRawDistribution(
					transcriptService, schemaService, configService);
		ArrayList<String> formattedDist = formatDist(distribution);
		currDist.setAll(formattedDist);
		transcriptVisibility.set(false);
		distributionVisibility.set(true);
		dataLabel.set("Raw Distribution:");
	}
	
	//Authors: Alex Benton
	public void displayDistribution(File file) {
		HashMap<String, int[]> distribution = CalculateRawDistribution.calculateRawDistribution(
				transcriptService, schemaService, configService);
		saveRawDist(distribution, file);
		ArrayList<String> formattedDist = formatDist(distribution);
		currDist.setAll(formattedDist);
		transcriptVisibility.set(false);
		distributionVisibility.set(true);
		dataLabel.set("Raw Distribution:");
	}
	
	//Daniel
	public void saveSchema(File file) {
		System.out.println("#########################################################");
		System.out.println("Called Save Schema");
		Workbook newFile = null;
		if(file != null) {
    		try(FileOutputStream out = new FileOutputStream(file)){
    			newFile = distWriter.writeSchema(new ArrayList<>(currSchemaList));
    			newFile.write(out);
    		} catch (FileNotFoundException e) {
				e.printStackTrace();
			} catch (IOException e) {
				e.printStackTrace();
			}finally {
				try {
					newFile.close();
				}catch(IOException e) {
					e.printStackTrace();
				}
			}
		}
	}
	
	//Authors: Judah Dairo
	public void saveConfig(File file) {
		System.out.println("#########################################################");
	    System.out.println("Called Save Config");
	    Workbook newFile = null;
	    if (file != null) {
	        try (FileOutputStream out = new FileOutputStream(file)) {
	            newFile = distWriter.writeConfig(new ArrayList<>(currConfigList));
	            newFile.write(out);
	        } catch (FileNotFoundException e) {
	            e.printStackTrace();
	        } catch (IOException e) {
	            e.printStackTrace();
	        } finally {
	            if (newFile != null) {
	                try {
	                    newFile.close();
	                } catch (IOException e) {
	                    e.printStackTrace();
	                }
	            }
	        }
	    }
	}
	
	//Authors: Alex Benton
	private ArrayList<String> formatDist(HashMap<String, int[]> distribution) {
		ArrayList<String> dist = new ArrayList<String>();
		distribution.forEach((k, v) -> {
			String oneLine = String.format("%-15s", k);
			for (int val : v) {
				oneLine += String.format("%15d", val);
			}
			dist.add(oneLine);
		});
		dist.sort(null);
		dist.add(0, schemaService.getSchema().getTitles());
		return dist;
	}
	
	//Authors: Alex Benton
	private void saveAreaDist(HashMap<String, int[]> dist, File file) {
		ArrayList<String> headers = getHeaders();
		headers.add(0, "Area");
		distWriter.writeAreaDist(dist, file, headers);
	}
	
	//Authors: Alex Benton
		private void saveRawDist(HashMap<String, int[]> dist, File file) {
			ArrayList<String> headers = getHeaders();
			headers.add(0, "Course");
			distWriter.writeRawDist(dist, file, headers);
		}
	
	//Authors: Alex Benton
	private ArrayList<String> getHeaders() {
		String titles = schemaService.getTitles();
		String[] tempTitles = titles.split(" ");
		for (int i = 0; i < tempTitles.length; ++i) {
			tempTitles[i] = tempTitles[i].trim();
		}
		ArrayList<String> headers = new ArrayList<>(Arrays.asList(tempTitles));
		headers.removeIf(x -> x.equals(""));
		return headers;
	}

	//Authors: Alex Benton
	public ObservableList<String> currentDistribution() {
		return currDist;
	}
	
	//Daniel
	public void openManageConfigGUI() {
    	ManageProgConfigBuilder configBuilder = new ManageProgConfigBuilder(this);
    	
    	Scene scene = new Scene(configBuilder.build(), 600, 350);
    	Stage stage = new Stage();
    	stage.setTitle("Manage Config");
        stage.setScene(scene);
        stage.show();
    	
	}
	//Daniel
	public void openManageDistributionGUI() {
		ManageDistSchemaBuilder distBuilder = new ManageDistSchemaBuilder(this);
    	
    	Scene scene = new Scene(distBuilder.build(), 600, 350);
    	Stage stage = new Stage();
    	stage.setTitle("Manage Schema");
        stage.setScene(scene);
        stage.show();
    	
	}
	//Daniel
	public void openCohortGUI() {
		CohortBuilder cohortBuilder = new CohortBuilder(this);
    	
    	Scene scene = new Scene(cohortBuilder.build(), 600, 350);
    	Stage stage = new Stage();
    	stage.setTitle("Manage Cohort");
        stage.setScene(scene);
        stage.show();
	}
	
	public HashMap<Integer, ArrayList<String>> displaySchema(){
		HashMap<Integer, ArrayList<String>> result = schemaService.getSchemaHash();
				
		return result;
	}
	public void loadSchemaHash() {
		HashMap<Integer, ArrayList<String>> result = schemaService.getSchemaHash();

		for(Integer key: result.keySet()) {
			String line = String.join(", ", result.get(key));
            currSchemaList.add(line);
		}
    }
	
	// Judah Dairo
	public void loadConfigHash() {
		HashMap<Integer, ArrayList<String>> result = configService.getConfigHash();                   

        currConfigList.clear();                                  
        for (Integer key : result.keySet()) {                    
            String line = String.join(", ", result.get(key));    
            currConfigList.add(line);                            
        }
	}
	
	public ArrayList<String> schemaArray(){
		return schemaService.getSchemaHash().get(0);
	}
	
	//helper method
	public static void printHashMap(HashMap<Integer, ArrayList<String>> map) {
		for(Integer key: map.keySet()) {
			ArrayList<String> values = map.get(key);
			
			System.out.println("Key: " + key);
			System.out.println("Values: " + values);
			System.out.println("-----------------------");
		}
	}
	
	

}



















