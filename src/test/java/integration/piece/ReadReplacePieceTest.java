package integration.piece;
import IP.TodoListApplication.App.Task;
import IP.TodoListApplication.App.TodoList;
import IP.TodoListApplication.DataSorting.DateSorting;
import IP.TodoListApplication.SaveRead.ReadFromFile;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.Assert.*;


public class ReadReplacePieceTest {

    private Path file;
    @Before
    public void setUp() throws IOException {
    TodoList.tasks.clear();
    file = Files.createTempFile("vvTest-", ".txt");
    }

    @Test
    public void readFromFile_replaceTaskWithSameId() throws Exception {
    ReadFromFile read=new ReadFromFile();
    Task oldTask = Task.buildTask("1", "OLD",
            DateSorting.parseDate("dd-MM-yyyy", "10-10-2026"),
            "todo", "OldProject");
    TodoList.tasks.put("1", oldTask);

    Files.write(file, "1,NEW,12-12-2026,done,Project1\n".getBytes());
    read.executeAction(file.toString());
    assertEquals(1, TodoList.tasks.size());
    assertTrue(TodoList.tasks.containsKey("1"));
    assertEquals("NEW", TodoList.tasks.get("1").getTitle());
    assertEquals("done", TodoList.tasks.get("1").getStatus());
    assertEquals("Project1", TodoList.tasks.get("1").getProjectName());

    }
    @After
    public void delete() throws IOException {
        Files.deleteIfExists(file);
    }


}
