# MyCalender – Tasks

A simple JavaFX desktop application for writing and storing daily tasks.
Choose a date (day, month, year), write a task for it, and the application
keeps all your tasks in a file so they are available the next time you open it.

## Features

- Select a date using three drop-down lists (day, month, year)
- Write or edit the task text for the selected date
- **Save** stores the text under the selected date
- **Load** shows the text stored for the selected date
- Tasks are loaded from a file you choose when the application starts
- Tasks are written to a file when the window is closed

## How it works

- Tasks are kept in memory in a `HashMap<Date, String>`, where the key is a
  custom `Date` class (day, month, year) and the value is the task text.
- `Date` overrides `equals()` and `hashCode()` by value, so the same date
  always maps to the same task.
- The whole map is saved and loaded using Java object serialization
  (`ObjectOutputStream` / `ObjectInputStream`).
- The user interface is defined in `Tasks.fxml` and controlled by
  `TasksController`.

## Project structure

| File                  | Description                                                        |
|-----------------------|--------------------------------------------------------------------|
| `Tasks.java`          | Application entry point. Loads `Tasks.fxml` and shows the window.  |
| `TasksController.java`| UI logic: date selection, save/load buttons, file handling.        |
| `Date.java`           | Serializable date class used as the key of the tasks map.          |
| `Tasks.fxml`          | Layout of the user interface.                                      |

## Requirements

- JDK 17 or newer
- [JavaFX SDK](https://gluonhq.com/products/javafx/) (use a version that matches your JDK)

## Build and run

Open a terminal in the project folder and replace the path below with the
path to the `lib` folder of your JavaFX SDK.

**Compile**

```
javac --module-path "C:\javafx-sdk-25\lib" --add-modules javafx.controls,javafx.fxml Date.java Tasks.java TasksController.java
```

**Run**

```
java --module-path "C:\javafx-sdk-25\lib" --add-modules javafx.controls,javafx.fxml Tasks
```

> `Tasks.fxml` must be located in the same folder as the compiled `.class` files.

## Usage

1. Start the application and choose the file that holds your saved tasks
   (cancel the dialog if you are starting fresh).
2. Pick a day, a month and a year.
3. Write your task in the text area and press **Save**.
4. To see the task of another date, select the date and press **Load**.
5. Close the window and choose a file to write your tasks to.

## Known limitations

- The day list always contains 1–31, regardless of the selected month.
- The year list is limited to 2020–2027.
- **Load** on a date with no saved task leaves the text area empty.

## Possible improvements

- Validate dates (for example, February 30)
- Save automatically to a fixed file instead of asking each time
- Add a delete button for tasks
- Show all dates that have saved tasks
