package unit;

import IP.TodoListApplication.App.Task;
import IP.TodoListApplication.App.TodoList;
import IP.TodoListApplication.Features.AddTask;
import org.junit.Before;
import org.junit.Test;

import java.time.LocalDate;

import static org.junit.Assert.*;

public class AddTaskTest {

    private AddTask addTask;

    @Before
    public void setUp() {
        addTask = new AddTask();
        TodoList.tasks.clear();
    }

    private void assertTask(Task task, String title, LocalDate dueDate, String status, String project) {
        assertNotNull("La tâche ne doit pas être nulle", task);
        assertEquals("Le titre est incorrect", title, task.getTitle());
        assertEquals("La date d'échéance est incorrecte", dueDate, task.getDueDate());
        assertEquals("Le statut est incorrect", status, task.getStatus());
        assertEquals("Le nom du projet est incorrect", project, task.getProjectName());
    }

    // cas nominaux

    @Test
    public void executeAction_shouldAddNewTask() {
        String command = "10,Réviser VV,20-10-2026,todo,ESIR";

        addTask.executeAction(command);

        assertTrue("La tâche 10 devrait exister dans la liste", TodoList.tasks.containsKey("10"));
        assertTask(TodoList.tasks.get("10"),
                "Réviser VV",
                LocalDate.of(2026, 10, 20),
                "todo",
                "ESIR");
    }

    // cas non nominaux

    @Test(expected = ArrayIndexOutOfBoundsException.class)
    public void executeAction_shouldFailForIncompleteCommand() {
        addTask.executeAction("11,Titre seul");
    }

    @Test(expected = java.time.format.DateTimeParseException.class)
    public void executeAction_shouldFailForInvalidDate() {
        addTask.executeAction("12,Test,10-13-2025,todo,Projet");
    }

    @Test
    public void executeAction_shouldOverwriteExistingId_whenCalledWithoutValidation() {
        TodoList.tasks.put("1", Task.buildTask("1", "Ancien", LocalDate.now(), "done", "P1"));

        addTask.executeAction("1,Nouveau,25-12-2025,todo,P2");

        assertTask(TodoList.tasks.get("1"),
                "Nouveau",
                LocalDate.of(2025, 12, 25),
                "todo",
                "P2");
    }
    @Test
    public void readUserInput_shouldReturnZeroWhenUserEntersZero() {
        System.setIn(new java.io.ByteArrayInputStream("0\n".getBytes()));
        assertEquals("0", addTask.readUserInput());
    }

}
