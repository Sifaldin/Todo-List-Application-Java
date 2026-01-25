package integration.workflow;

import IP.TodoListApplication.App.TodoList;
import IP.TodoListApplication.DataSorting.DateSorting;
import IP.TodoListApplication.Features.AddTask;
import IP.TodoListApplication.Features.EditTask;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class AddEditTest {
    @Before
    public void setUp() {

        TodoList.tasks.clear();
    }
    @Test
    public void add_editmultipleFields_verify() {
        AddTask addTask = new AddTask();
        EditTask editTask = new EditTask();

        addTask.executeAction("1,test1,12-12-2026,todo,Project1");
        assertTrue(TodoList.tasks.containsKey("1"));
        editTask.executeAction("1,updatedTitle,-,done,ProjectX");

        assertEquals("updatedTitle", TodoList.tasks.get("1").getTitle());
        assertEquals("done", TodoList.tasks.get("1").getStatus());
        assertEquals("ProjectX", TodoList.tasks.get("1").getProjectName());
        assertEquals(
                DateSorting.parseDate("dd-MM-yyyy", "12-12-2026"),
                TodoList.tasks.get("1").getDueDate()
        );
    }
}
