package team17.sta;

import java.io.IOException;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import team17.sta.ui.builders.ViewBuilder;
import team17.sta.ui.viewmodels.ViewModel;

public class Main extends Application{

		public static void main(String[] args) {
			launch(args);
		}
		@Override
		public void start(Stage primaryStage) throws IOException {
			ViewModel viewModel = new ViewModel();
			ViewBuilder viewBuilder = new ViewBuilder(viewModel);
			
			
			Scene scene = new Scene(viewBuilder.build(), 250, 100);
	        primaryStage.setTitle("Main Screen");
	        primaryStage.setScene(scene);
	        primaryStage.show();
		}
}