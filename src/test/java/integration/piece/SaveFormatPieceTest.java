package integration.piece;

import IP.TodoListApplication.App.TodoList;
import IP.TodoListApplication.Features.AddTask;
import IP.TodoListApplication.SaveRead.SaveTasksToFile;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.Assert.*;
public class SaveFormatPieceTest {
    private Path file;
    @Before
    public void setUp() throws IOException {
        TodoList.tasks.clear();
        file = Files.createTempFile("vvtest", ".txt");
    }

    @Test
    public void saveTasks_writesOneLinePerTask() throws Exception {
        AddTask add=new AddTask();
        SaveTasksToFile save=new SaveTasksToFile();

        add.executeAction("1,test1,12-12-2026,todo,Project1");
        add.executeAction("2,test2,13-12-2026,done,Project2");
        save.executeAction(file.toString());

        List<String> lines = Files.readAllLines(file);

        assertEquals(2, lines.size());
        String content = String.join("\n", lines);
        assertTrue(content.contains("1,test1"));
        assertTrue(content.contains("2,test2"));

    }
    @After
    public void delete() throws IOException {
        Files.deleteIfExists(file);
    }
}
