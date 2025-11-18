package team17.sta.ui.builders;

import java.io.File;

import javafx.event.EventHandler;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import team17.sta.ui.viewmodels.PackageExplorer;

public class ViewBuilder {

	public static Region build(Stage prim) {
		VBox vbox = new VBox(button(prim));
		return vbox;
	}

	private static Node button(Stage prim) {
		Button chooser = new Button("Choose a folder");
		chooser.setOnAction(e -> PackageExplorer.getFolder(prim));
		return chooser;
	}

}