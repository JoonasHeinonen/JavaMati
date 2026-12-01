package application;
	
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.stage.Stage;
import map.MapControl;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;

public class Main extends Application {

	final int[] dimensions = {800, 600};
	
	@Override
	public void start(Stage primaryStage) {
		try {
			BorderPane root = new BorderPane();
			WebView webView = new WebView();
			root.setCenter(webView);
			WebEngine engine = webView.getEngine();
			MapControl control = new MapControl();

			engine.load(
			    getClass()
			        .getResource("/map/index.html")
			        .toExternalForm()
			);
			
			Scene scene = new Scene(createContents(webView, control.controls()), dimensions[0], dimensions[1]);
			primaryStage.setTitle("Java Mati");
			primaryStage.setWidth(dimensions[0]);
            primaryStage.setHeight(dimensions[1]);
            primaryStage.setResizable(false);
			primaryStage.setScene(scene);
			primaryStage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
    private Region createContents(WebView map, HBox ctrls) {
        VBox results = new VBox(20, ctrls, map);
        results.setAlignment(Pos.CENTER);
        return results;
    }
	
	public static void main(String[] args) {
		launch(args);
	}
}
