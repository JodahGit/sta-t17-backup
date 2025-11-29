package team17.sta.ui.builders;

import javafx.geometry.Insets;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.util.Builder;


public class RawDistributionViewBuilder implements Builder<Region>{
	@Override
    public Region build() {
		VBox root = new VBox(15);
		root.setPadding(new Insets(20));
		return root;
    }
}
