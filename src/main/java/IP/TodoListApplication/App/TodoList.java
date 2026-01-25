package IP.TodoListApplication.App;

import IP.TodoListApplication.Features.*;
import IP.TodoListApplication.DataSorting.*;
import IP.TodoListApplication.SaveRead.*;

import java.util.*;

/**
* This class is part of the TodoList Application.
* <p>
* ToDolIST is the main entity where all classes and
* features are connected and implemented.
*
* @author Sif Aldin Abbas
* @version 2020.10.24
*/
public class TodoList {

/**
 * linkedHashMap was used to maintain insertion order
 * <p>
 * applicationRunning is used as an indicator and a boolean expression
 * in the loops and switch statements below
 */
public static Map<String, Task> tasks = new LinkedHashMap<>();
public static boolean applicationRunning = true;

/**
 * This method start the application by running an infinite loop
 * to make sure the app keeps running as long as we are using it
 * and using the switch statement implemented in another method
 */

public void start() {
    showApplicationTitle();
    while (TodoList.applicationRunning) {
        showAvailableActions();
        int actionNumber = readAction();
        executeAction(actionNumber);

    }
}

/**
 * This method runs a switch statement in where it instantiate objects
 * made of classes that I created as features of the application
 * <p>
 * for it to be used to in the start() method
 *
 * @param actionNumber the action that the user will insert
 */



public void executeAction(int actionNumber) {
    switch (actionNumber) {
        case Actions.ADD_TASK:
            handleAddTask();
            break;
        case Actions.MARK_AS_DONE:
            handleMarkAsDone();
            break;
        case Actions.REMOVE_TASK:
            handleRemoveTask();
            break;
        case Actions.EDIT_TASK:
            handleEditTask();
            break;
        case Actions.DISPLAY_ALL_TASKS:
            handleDisplayAllTasks();
            break;
        case Actions.SORT_TASKS_BY_DATE:
            handleSortTasksByDate();
            break;
        case Actions.SORT_TASKS_PROJECT:
            handleSortTasksByProject();
            break;
        case Actions.SAVE_TASKS_TO_FILE:
            handleSaveTasksToFile();
            break;
        case Actions.READ_FROM_FILE:
            handleReadFromFile();
            break;
        case Actions.EXIT:
            handleExit();
            break;
        default:
            System.out.println("Unknown action. Please try again.");
            break;
    }
}

private void handleAddTask() {
    Actions action = new AddTask();
    action.showActionsInformation();
    String command = action.readUserInput();
    if (!"0".equals(command)) {
        action.executeAction(command);
    }
}

private void handleMarkAsDone() {
    if (tasks.isEmpty()) {
        System.out.println("Your List is empty, add tasks first! ");
        return;
    }
    Actions action = new MarkAsDone();
    action.showActionsInformation();
    String id = action.readUserInput();
    if (!"0".equals(id)) {
        action.executeAction(id);
    }
}

private void handleRemoveTask() {
    if (tasks.isEmpty()) {
        System.out.println("Your list is empty, add tasks first! ");
        return;
    }
    Actions action = new RemoveTask();
    action.showActionsInformation();
    String id = action.readUserInput();
    if (!"0".equals(id)) {
        action.executeAction(id);
    }
}

private void handleEditTask() {
    if (tasks.isEmpty()) {
        System.out.println("Your list is empty, add tasks first! ");
        return;
    }
    Actions action = new EditTask();
    action.showActionsInformation();
    String editCommand = action.readUserInput();
    if (!"0".equals(editCommand)) {
        action.executeAction(editCommand);
    }
}

private void handleDisplayAllTasks() {
    if (tasks.isEmpty()) {
        System.out.println("Your list is empty, add tasks first! ");
        return;
    }
    Actions action = new TasksDisplay();
    action.showActionsInformation();
    action.executeAction(null);
}

private void handleSortTasksByDate() {
    Actions action = new DateSorting();
    action.executeAction(null);
}

private void handleSortTasksByProject() {
    Actions action = new ProjectSorting();
    action.executeAction(null);
}

private void handleSaveTasksToFile() {
    if (tasks.isEmpty()) {
        System.out.println("There are no tasks to be saved!");
        return;
    }
    Actions action = new SaveTasksToFile();
    action.showActionsInformation();
    String path = action.readUserInput();
    if (!"0".equals(path)) {
        action.executeAction(path);
    }
}

private void handleReadFromFile() {
    Actions action = new ReadFromFile();
    action.showActionsInformation();
    String path = action.readUserInput();
    if (!"0".equals(path)) {
        action.executeAction(path);
    }
}

private void handleExit() {
    applicationRunning = false;
}




/**
 * This method will only welcome the user by printing out
 * the application title to help with the visualization
 */
public void showApplicationTitle() {
    System.out.println("To DO List Application");
    System.out.println("-----------------------");
}

/**
 * This method will display all the actions/features
 * that the user might need, to ease the application usage.
 * <p>
 * Will be used to print all valid actions
 */
public void showAvailableActions() {
    System.out.println("");
    System.out.println("1. Add a task");
    System.out.println("2. Mark task as done");
    System.out.println("3. Remove task ");
    System.out.println("4. Edit task");
    System.out.println("5. Display all tasks");
    System.out.println("6. Sort tasks by date");
    System.out.println("7. sort tasks by project");
    System.out.println("8. save tasks to file");
    System.out.println("9. read from file");
    System.out.println("10. Exit");
    System.out.println("");
}

/**
 * readAction will allow the user to chose an action from the list,
 * checks if its a valid insertion by the user
 * then pass it to the start() method
 *
 * @return userInput to the start() method, for it to be used
 */
public int readAction() {
    List<Integer> availableActions = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
    while (true) {
        try {
            System.out.print("Enter action: ");
            Scanner scan = new Scanner(System.in);
            int action = scan.nextInt();
            if (availableActions.contains(action)) {
                return action;
            } else {
                System.out.println("Please enter a valid action from the list: ");
            }
        } catch (Exception e) {
            System.out.println("Action must be a number...");

        }
    }
}
}
