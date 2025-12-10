import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

/**
 * This panel is the basic panel, inside which other panels are placed. Before
 * beginning to implement, design the structure of your GUI in order to
 * understand what panels go inside which ones, and what buttons or other
 * components go in which panels.
 * 
 * @author ralexander
 *
 */
//make the main panel's layout be a VBox
public class FXMainPane extends VBox {

	// student Task #2:
	// declare five buttons, a label, and a textfield
	// declare two HBoxes
	private Button button1, button2, button3, button4, button5;
	private Label label;
	private TextField textfield;
	private HBox hBox1, hBox2;

	// student Task #4:
	// declare an instance of DataManager
	private DataManager dataManager;

	/**
	 * The MainPanel constructor sets up the entire GUI in this approach. Remember
	 * to wait to add a component to its containing component until the container
	 * has been created. This is the only constraint on the order in which the
	 * following statements appear.
	 */
	FXMainPane() {
		// student Task #2:
		// instantiate the buttons, label, and textfield
		button1 = new Button("Hello");
		button2 = new Button("Howdy");
		button3 = new Button("Chinese");
		button4 = new Button("Clear");
		button5 = new Button("Exit");

		label = new Label("Feedback:");
		textfield = new TextField();

		// instantiate the HBoxes
		hBox1 = new HBox();
		hBox2 = new HBox();

		// student Task #4:
		// instantiate the DataManager instance
		dataManager = new DataManager();

		// set margins and set alignment of the components
		// Set alignment for HBoxes to center the components
		hBox1.setAlignment(Pos.CENTER);
		hBox2.setAlignment(Pos.CENTER);

		// Set margins for components in hBox1 (buttons)
		Insets inset = new Insets(10); // [cite: 56]
		HBox.setMargin(button1, inset); // [cite: 55]
		HBox.setMargin(button2, inset);
		HBox.setMargin(button3, inset);
		HBox.setMargin(button4, inset);
		HBox.setMargin(button5, inset);

		// Set margins for components in hBox2 (label and textfield)
		HBox.setMargin(label, inset);
		HBox.setMargin(textfield, inset);

		// Set button action handlers
		ButtonHandler handler = new ButtonHandler(); //
		button1.setOnAction(handler); //
		button2.setOnAction(handler);
		button3.setOnAction(handler);
		button4.setOnAction(handler);
		button5.setOnAction(handler);

		// student Task #3:
		// add the label and textfield to one of the HBoxes
		hBox2.getChildren().addAll(label, textfield); //

		// add the buttons to the other HBox
		hBox1.getChildren().addAll(button1, button2, button3, button4, button5); //

		// add the HBoxes to this FXMainPanel (a VBox)
		this.getChildren().addAll(hBox1, hBox2); //
	}

	// Task #4:
	// create a private inner class to handle the button clicks
	private class ButtonHandler implements EventHandler<ActionEvent> { //
		@Override
		public void handle(ActionEvent event) { //

			// Get the target object that caused the event
			Object selectedButton = event.getTarget();

			// Implement an if-else-if structure to handle button selection
			if (selectedButton == button1) { // "Hello"
				textfield.setText(dataManager.getHello()); //
			} else if (selectedButton == button2) { // "Howdy"
				textfield.setText(dataManager.getHowdy()); //
			} else if (selectedButton == button3) { // "Chinese"
				textfield.setText(dataManager.getChinese()); //
			} else if (selectedButton == button4) { // "Clear"
				textfield.setText(""); //
			} else if (selectedButton == button5) { // "Exit"
				Platform.exit(); //
				System.exit(0); //
			}
		}
	}
}