package integration.workflow;

import IP.TodoListApplication.App.Task;
import IP.TodoListApplication.App.TodoList;
import IP.TodoListApplication.DataSorting.DateSorting;
import IP.TodoListApplication.Features.AddTask;
import IP.TodoListApplication.Features.RemoveTask;

import org.junit.Before;
import org.junit.Test;

import java.util.Iterator;

import static org.junit.Assert.*;

public class AddDeleteSortTestIT {

@Before
public void setUp() {
    TodoList.tasks.clear();
}

@Test
public void add_delete_sort_shouldKeepCorrectOrder() {
    AddTask add = new AddTask();
    RemoveTask remove = new RemoveTask();
    DateSorting sort = new DateSorting();

    add.executeAction("1,T1,20-12-2026,todo,P");
    add.executeAction("2,T2,10-12-2026,todo,P");
    add.executeAction("3,T3,15-12-2026,todo,P");

    assertEquals(3, TodoList.tasks.size());


    remove.executeAction("3");

    assertEquals(2, TodoList.tasks.size());
    assertFalse(TodoList.tasks.containsKey("3"));

    sort.executeAction("sort");

    Iterator<Task> it = TodoList.tasks.values().iterator();
    assertEquals("2", it.next().getId());
    assertEquals("1", it.next().getId());
    assertFalse(it.hasNext());
}
}
