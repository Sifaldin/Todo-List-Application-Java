package integration.workflow;

import IP.TodoListApplication.App.TodoList;
import IP.TodoListApplication.Features.AddTask;
import IP.TodoListApplication.SaveRead.ReadFromFile;
import IP.TodoListApplication.SaveRead.SaveTasksToFile;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;



public class AddSaveCorruptReadTest {
    private Path file;
    @Before
    public void setUp() throws IOException {
        TodoList.tasks.clear();
        file= Files.createTempFile("todoListAppIntegrationTesting",".txt");
    }

    AddTask addTask = new AddTask();
    SaveTasksToFile save = new SaveTasksToFile();
    ReadFromFile read = new ReadFromFile();

    @Test
    public void add_save_corruptMemory_read_restoresFromFile() throws Exception {
        addTask.executeAction("1,test1,12-12-2026,todo,Project1");
        save.executeAction(file.toString());

        assertTrue(TodoList.tasks.containsKey("1"));
        TodoList.tasks.get("1").setTitle("XXXXXXXX");
        TodoList.tasks.get("1").setStatus("done");
        TodoList.tasks.get("1").setProjectName("BADPROJ");

        assertEquals("XXXXXXXX", TodoList.tasks.get("1").getTitle());
        assertEquals("done", TodoList.tasks.get("1").getStatus());

        read.executeAction(file.toString());

        assertEquals(1, TodoList.tasks.size());
        assertEquals("test1", TodoList.tasks.get("1").getTitle());
        assertEquals("todo", TodoList.tasks.get("1").getStatus());
        assertEquals("Project1", TodoList.tasks.get("1").getProjectName());

}
    @After
    public void delete() throws IOException {
        Files.deleteIfExists(file);
    }

}
