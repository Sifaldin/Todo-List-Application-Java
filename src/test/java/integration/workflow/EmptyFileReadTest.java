package integration.workflow;

import IP.TodoListApplication.App.TodoList;
import IP.TodoListApplication.SaveRead.ReadFromFile;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.Assert.assertEquals;

public class EmptyFileReadTest {

    Path emptyFile;

    @Before
    public void setUp() throws IOException {
        TodoList.tasks.clear();
        emptyFile = Files.createTempFile("testEmpty", ".txt");
    }

    @Test
    public void readFromEmptyFile_keepsTasksEmpty_DoesNotCrash() throws IOException {
        ReadFromFile read = new ReadFromFile();
        Files.write(emptyFile, new byte[0]);
        read.executeAction(emptyFile.toString());
        assertEquals(0, TodoList.tasks.size());

    }
    @After
    public void delete() throws IOException {
        Files.deleteIfExists(emptyFile);
    }
}
