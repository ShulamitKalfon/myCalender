import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Entry point class for the JavaFX Tasks application.
 * Loads the UI layout from an FXML file and displays it in the primary stage.
 */
public class Tasks extends Application{ 
	
	/**
	 * Initializes and displays the primary window of the application.
	 *
	 * @param stage the primary stage for this JavaFX application
	 * @throws Exception if loading the FXML resource or creating the scene fails
	 */
	public void start(Stage stage) throws Exception{ 
		// Load the root UI node hierarchy from Tasks.fxml
		Parent root = (Parent) FXMLLoader.load(getClass().getResource("Tasks.fxml")); 
		// Create a scene containing the loaded root node
		Scene scene = new Scene(root); 
		// Set the window title
		stage.setTitle("Tasks"); 
		// Attach the scene to the stage
		stage.setScene(scene); 
		// Display the stage to the user
		stage.show(); 
	} 
	
	/**
	 * Standard Java entry point that launches the JavaFX application lifecycle.
	 *
	 * @param args command-line arguments passed to the application
	 */
	public static void main(String[] args) { 
		// Launch the JavaFX runtime and invoke start()
		launch(args); 
		// Print a blank line after the application exits
		System.out.println();
	} 
}