package team17.sta.ui.viewmodels;

import java.io.File;
import java.io.IOException;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import team17.sta.ui.builders.ViewBuilder;

public class PackageExplorer extends Application{

	public static void main(String[] args) {
		launch(args);
	}
	@Override
	public void start(Stage primStage) throws IOException {
		primStage.setTitle("FileFinder");
		Scene scene = new Scene(ViewBuilder.build(primStage), 400, 300);
		primStage.setScene(scene);
		primStage.show();
	}

	public static File getFolder(Stage primStage) {
		FileChooser explorer = new FileChooser();
		File file = explorer.showOpenDialog(primStage);
		return file;
	}
	
}
