package integration.workflow;

import IP.TodoListApplication.App.Task;
import IP.TodoListApplication.App.TodoList;
import IP.TodoListApplication.DataSorting.ProjectSorting;
import IP.TodoListApplication.Features.AddTask;
import IP.TodoListApplication.Features.EditTask;
import org.junit.Before;
import org.junit.Test;

import java.util.Iterator;

import static org.junit.Assert.*;

public class AddEditSortByProjectIT {

@Before
public void setUp() {
    TodoList.tasks.clear();
}

@Test
public void add_editProject_sortByProject_shouldChangeOrder() {
    AddTask add = new AddTask();
    EditTask edit = new EditTask();
    ProjectSorting sort = new ProjectSorting();

    add.executeAction("1,T1,12-12-2026,todo,A");
    add.executeAction("2,T2,13-12-2026,todo,M");
    add.executeAction("3,T3,14-12-2026,todo,Z");

    assertEquals(3, TodoList.tasks.size());

    sort.executeAction("sort");
    Iterator<Task> before = TodoList.tasks.values().iterator();
    assertEquals("1", before.next().getId());
    assertEquals("2", before.next().getId());
    assertEquals("3", before.next().getId());

    edit.executeAction("3,-,-,-,0");
    assertEquals("0", TodoList.tasks.get("3").getProjectName());

    sort.executeAction("sort");

    Iterator<Task> after = TodoList.tasks.values().iterator();
    assertEquals("3", after.next().getId());
    assertEquals("1", after.next().getId());
    assertEquals("2", after.next().getId());
}
}
