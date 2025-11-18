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
		public void start(Stage primStage) throws IOException {
			ViewModel viewModel = new ViewModel();
			ViewBuilder viewBuilder = new ViewBuilder();
			primStage.setTitle("MainScreen");
			Scene scene = new Scene(ViewBuilder.build(primStage), 400, 300);
			primStage.setScene(scene);
			primStage.show();
		}
}