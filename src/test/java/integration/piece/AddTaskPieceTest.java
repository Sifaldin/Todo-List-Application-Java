package integration.piece;

import IP.TodoListApplication.App.TodoList;
import IP.TodoListApplication.Features.AddTask;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class AddTaskPieceTest {

@Before
public void setUp() {
    TodoList.tasks.clear();
}

@Test
public void executeAction_shouldInsertTaskIntoMap() {
    AddTask addTask = new AddTask();
    addTask.executeAction("1,test1,12-12-2026,todo,Project1");
    assertEquals(1, TodoList.tasks.size());
    assertTrue(TodoList.tasks.containsKey("1"));
    assertEquals("test1", TodoList.tasks.get("1").getTitle());
    assertEquals("todo", TodoList.tasks.get("1").getStatus());
    assertEquals("Project1", TodoList.tasks.get("1").getProjectName());
}
}