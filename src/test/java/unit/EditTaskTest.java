package unit;

import IP.TodoListApplication.App.Task;
import IP.TodoListApplication.App.TodoList;
import IP.TodoListApplication.Features.EditTask;
import org.junit.Before;
import org.junit.Test;

import java.time.LocalDate;

import static org.junit.Assert.*;

public class EditTaskTest {

    private EditTask editTask;

    @Before
    public void setUp() {
        editTask = new EditTask();
        TodoList.tasks.clear();

        Task initialTask = Task.buildTask(
                "1",
                "Titre Initial",
                LocalDate.of(2024, 1, 1),
                "todo",
                "Projet Initial"
        );
        TodoList.tasks.put("1", initialTask);
    }

    private void assertTask(Task task, String title, LocalDate dueDate, String status, String project) {
        assertNotNull("La tâche ne doit pas être nulle", task);
        assertEquals("Le titre est incorrect", title, task.getTitle());
        assertEquals("La date d'échéance est incorrecte", dueDate, task.getDueDate());
        assertEquals("Le statut est incorrect", status, task.getStatus());
        assertEquals("Le nom du projet est incorrect", project, task.getProjectName());
    }

    // Cas nominaux

    @Test
    public void executeAction_shouldUpdateOnlyTitle() {
        editTask.executeAction("1,Nouveau Titre,-,-,-");

        Task task = TodoList.tasks.get("1");
        assertTask(task,
                "Nouveau Titre",
                LocalDate.of(2024, 1, 1),
                "todo",
                "Projet Initial"
        );
    }

    @Test
    public void executeAction_shouldUpdateEverythingExceptTitle() {
        editTask.executeAction("1,-,15-12-2025,done,Nouveau Projet");

        Task task = TodoList.tasks.get("1");
        assertTask(task,
                "Titre Initial",
                LocalDate.of(2025, 12, 15),
                "done",
                "Nouveau Projet"
        );
    }

    @Test
    public void executeAction_noChangesApplied_shouldKeepSameState() {
        editTask.executeAction("1,-,-,-,-");

        Task task = TodoList.tasks.get("1");
        assertTask(task,
                "Titre Initial",
                LocalDate.of(2024, 1, 1),
                "todo",
                "Projet Initial"
        );
    }

    // Cas non nominaux

    @Test(expected = NullPointerException.class)
    public void executeAction_shouldFailForNonExistentId() {
        editTask.executeAction("99,Titre,-,-,-");
    }

    @Test(expected = ArrayIndexOutOfBoundsException.class)
    public void executeAction_shouldFailForShortCommand() {
        editTask.executeAction("1,Nouveau Titre");
    }

    @Test(expected = ArrayIndexOutOfBoundsException.class)
    public void executeAction_shouldFailForEmptyCommand() {
        editTask.executeAction("");
    }

    @Test(expected = java.time.format.DateTimeParseException.class)
    public void executeAction_shouldFailForInvalidDateFormat() {
        editTask.executeAction("1,-,date-invalide,-,-");
    }


    @Test
    public void executeAction_shouldAllowEmptyTitleIfProvided() {
        editTask.executeAction("1,,-,-,-");

        Task task = TodoList.tasks.get("1");
        assertTask(task,
                "",
                LocalDate.of(2024, 1, 1),
                "todo",
                "Projet Initial"
        );
    }
    @Test
    public void executeAction_shouldUpdateOnlyStatus() {
        editTask.executeAction("1,-,-,done,-");

        assertTask(TodoList.tasks.get("1"),
                "Titre Initial",
                LocalDate.of(2024, 1, 1),
                "done",
                "Projet Initial");
    }



}
