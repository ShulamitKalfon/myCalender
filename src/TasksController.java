import java.util.HashMap;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;

/**
 * Controller class for the Tasks JavaFX application.
 * Manages date selection, task text editing, saving and loading tasks via object serialization,
 * and persisting data when the window closes.
 */
public class TasksController {

    // Text area for displaying and editing the task description for the selected date
    @FXML
    private TextArea area;

    // ComboBoxes for selecting the day, month, and year
    @FXML
    private ComboBox<String> dayC, monthC,yearC;

    // Root vertical container used to access the current scene and window
    @FXML
    private VBox vbox;

    // In-memory map associating each Date with its corresponding task text
    private HashMap<Date,String> h;

    /**
     * Initializes UI controls, loads existing tasks from disk, and registers
     * a window close handler once the scene graph is attached.
     */
    @FXML
    public void initialize() {
    	// Populate the date ComboBoxes and initialize the task map
    	initComboBox();
    	// Load previously saved tasks from a chosen file
    	loadFromFile();
    	// Defer attaching the close event until after the scene and window are initialized
    	Platform.runLater(()->{
    		addClosingEvent();
    	});
    }

    /**
     * Populates day, month, and year ComboBoxes with default ranges and initial values,
     * and initializes the tasks HashMap.
     */
    private void initComboBox()
    {
    	final int START =1, DAYS =31, MONTHS = 12, START_YEAR = 2020, END_YEAR = 2027;
    	// Initialize an empty map to store tasks by Date
    	h = new HashMap<Date,String>();
    	// Populate days 1..31 and set default selection
    	for( int i = START;i<=DAYS;i++)
    	{
    		dayC.getItems().add(String.valueOf(i));
    	
    	}
    	dayC.setValue(START +"");
    	
    	// Populate months 1..12 and set default selection
    	for( int i = START;i<=MONTHS;i++)
    	{
    		monthC.getItems().add(String.valueOf(i));
    	
    	}
    	monthC.setValue(START +"");
    	
    	// Populate years START_YEAR..END_YEAR and set default selection
    	for( int i = START_YEAR;i<=END_YEAR;i++)
    	{
    		yearC.getItems().add(String.valueOf(i));
    	
    	}
    	yearC.setValue(START_YEAR +"");
    }

    /**
     * Event handler for the Load button; displays the task saved for the currently selected date.
     *
     * @param event the action event triggered by clicking the Load button
     */
    @FXML
    void loadPressed(ActionEvent event) {
    	Date d = getCurrentDate();
    	area.setText(h.get(d));
    }
    
    /**
     * Builds a {@link Date} object from the values currently selected in the day, month, and year ComboBoxes.
     *
     * @return a Date instance representing the selected day, month, and year
     */
    private Date getCurrentDate()
    {
    	return new Date(Integer.parseInt(dayC.getValue()),Integer.parseInt(monthC.getValue()),Integer.parseInt(yearC.getValue()));
    	
    }
   
    /**
     * Event handler for the Save button; stores the current text area content under the selected date.
     *
     * @param event the action event triggered by clicking the Save button
     */
    @FXML
    void savePressed(ActionEvent event) {
    	Date d = getCurrentDate();
    	h.put(d, area.getText());
    }

    /**
     * Prompts the user for a file and serializes the tasks HashMap to it.
     */
    private void saveToFile()
    {
    	File file = getFile();
    	if(file!=null)
    	{
    		try {
    			// Open output streams and write the serialized HashMap
    			FileOutputStream fo = new FileOutputStream(file);
    			ObjectOutputStream out = new ObjectOutputStream(fo);
    			out.writeObject(h);;
    			// Close streams after writing
    			out.close();
    			fo.close();
    		}catch(FileNotFoundException e) {
    			e.printStackTrace();
    		}catch(IOException e) {
    			e.printStackTrace();
    		}
    	}
    }
    
    /**
     * Prompts the user for a file and deserializes the tasks HashMap from it.
     */
    private void loadFromFile()
    {
    	File file = getFile();
    	if(file!=null)
    	{
    		try {
    			// Open input streams and read the serialized HashMap
    			FileInputStream fi = new FileInputStream(file);
    			ObjectInputStream ois = new ObjectInputStream(fi);
    			h = (HashMap<Date,String>)ois.readObject();
    			// Close streams after reading
    			ois.close();
    			fi.close();
    		}catch(FileNotFoundException e) {
    			e.printStackTrace();
    		}catch(IOException e) {
    			e.printStackTrace();
    		}catch(ClassNotFoundException e) {
    			e.printStackTrace();
    		}
    	}
    }
    
    /**
     * Opens a file chooser dialog starting in the current directory so the user can pick a file.
     *
     * @return the selected {@link File}, or {@code null} if the dialog was cancelled
     */
    private File getFile()
    {
    	FileChooser fileChooser = new FileChooser();
    	fileChooser.setTitle("select a file");
    	fileChooser.setInitialDirectory(new File("."));
    	return fileChooser.showOpenDialog(null);
    }
    
    /**
     * Attaches a close-request event handler to the window so tasks are saved when closing.
     */
    private void addClosingEvent() {
    	// Retrieve the Stage associated with the root VBox
    	Stage stage = (Stage)((Node) vbox).getScene().getWindow();
    	// Save tasks to file when a window close request is triggered
    	stage.getScene().getWindow().addEventHandler(WindowEvent.WINDOW_CLOSE_REQUEST,event->{
    		saveToFile();
    });

}
}