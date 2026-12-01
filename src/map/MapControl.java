package map;

import javafx.scene.control.Button;
import javafx.scene.layout.HBox;

/**
 * Class to control the map operations.
 */
public class MapControl {

	public HBox controls() {
		Button circleButton = new Button("Circle");
		Button squareButton = new Button("Square");
		return new HBox(20, circleButton, squareButton);
	}

}
