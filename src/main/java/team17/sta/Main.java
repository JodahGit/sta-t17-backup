package team17.sta;

import java.io.IOException;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import team17.sta.dataaccess.CSVTranscriptReader;
import team17.sta.dataaccess.ExcelConfigDistReader;
import team17.sta.dataaccess.ExcelDistWriter;
import team17.sta.model.ConfigService;
import team17.sta.model.ConfigurationReader;
import team17.sta.model.DistWriter;
import team17.sta.model.SchemaReader;
import team17.sta.model.SchemaService;
import team17.sta.model.TranscriptReader;
import team17.sta.model.TranscriptService;
import team17.sta.ui.builders.ManageProgConfigBuilder;
import team17.sta.ui.builders.ViewBuilder;
import team17.sta.ui.viewmodels.ViewModel;

public class Main extends Application{

		public static void main(String[] args) {
			launch(args);
		}
		@Override
		public void start(Stage primaryStage) throws IOException {
			
			TranscriptReader reader = new CSVTranscriptReader();
			TranscriptService service = new TranscriptService(reader);
			
			ConfigurationReader cReader = new ExcelConfigDistReader();
			ConfigService cService = new ConfigService(cReader);
			
			SchemaReader sReader = new ExcelConfigDistReader();
			SchemaService sService = new SchemaService(sReader);
			
			DistWriter distWriter = new ExcelDistWriter();
			
			
			ViewModel viewModel = new ViewModel(service, cService,sService, distWriter);
			ViewBuilder viewBuilder = new ViewBuilder(viewModel);

			
			Scene scene = new Scene(viewBuilder.build(), 500, 350);
	        primaryStage.setTitle("Main Screen");
	        primaryStage.setScene(scene);
	        primaryStage.show();
		}
		
}