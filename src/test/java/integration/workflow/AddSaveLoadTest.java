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

public class AddSaveLoadTest {

    private Path file;

    @Before
    public void setUp() throws IOException {
        TodoList.tasks.clear();
        file= Files.createTempFile("todoListAppIntegrationTesting",".txt");
    }

    @Test
    public void add_saveToFile_clear_restoreFromFile(){
        AddTask addTask=new AddTask();
        SaveTasksToFile saveTasksToFile=new SaveTasksToFile();
        ReadFromFile readFromFile=new ReadFromFile();
        String task="1,test1,12-12-2026,todo,Project1";


        addTask.executeAction(task);
        assertEquals(1,TodoList.tasks.size());
        assertTrue(TodoList.tasks.containsKey("1"));
        saveTasksToFile.executeAction(file.toString());
        TodoList.tasks.clear();
        assertEquals(0,TodoList.tasks.size());
        readFromFile.executeAction(file.toString());

        assertEquals(1,TodoList.tasks.size());
        assertTrue(TodoList.tasks.containsKey("1"));
        assertEquals("test1",TodoList.tasks.get("1").getTitle());
        assertEquals("todo",TodoList.tasks.get("1").getStatus());
    }
    @After
    public void delete() throws IOException {
        Files.deleteIfExists(file);
    }
}
