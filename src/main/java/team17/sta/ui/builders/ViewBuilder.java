package team17.sta.ui.builders;

import java.io.File;

import javafx.event.EventHandler;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.util.Builder;
import team17.sta.ui.viewmodels.ViewModel;

public class ViewBuilder implements Builder<Region>{
	ViewModel viewModel;
	
	public ViewBuilder(ViewModel viewModel)	{	
		this.viewModel = viewModel;		
	}
	
	@Override
	public Region build() {
		VBox result = new VBox(10, button());
        result.setPadding(new javafx.geometry.Insets(10));
		return result;
	}

	private Node button() {
		Label ph = new Label("Place Holder");
		return ph;
	}

}