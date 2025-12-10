import java.io.IOException;

import javafx.application.Application;
import javafx.scene.Scene; // Import added for Scene
import javafx.stage.Stage;

public class FXDriver extends Application {

	/**
	 * The main method for the GUI example program JavaFX version
	 * 
	 * @param args not used
	 * @throws IOException
	 */

	public static void main(String[] args) {

		launch(args); // [cite: 11]

	}

	@Override

	public void start(Stage stage) throws IOException { // [cite: 12]

		// student Task #1:

		// instantiate the FXMainPane, name it root
		FXMainPane root = new FXMainPane(); //

		// set the scene to hold root
		// i'm gonna use 400 and 100 so there's enough space for the buttons
		stage.setScene(new Scene(root, 400, 100)); //

		// set stage title
		stage.setTitle("Hello World GUI");

		// display the stage
		stage.show();

	}

}