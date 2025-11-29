package team17.sta.ui.builders;

import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.util.Builder;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.geometry.Insets;

public class AreaDistributionViewBuilder implements Builder<Region>{
	@Override
    public Region build() {
		VBox root = new VBox(15,titleLabel());
		root.setPadding(new Insets(20));
		return root;
    }
	
	private Node titleLabel() {
		Label result = new Label("Course Grade Distributions [AREA]");
		return result;
	}
}
