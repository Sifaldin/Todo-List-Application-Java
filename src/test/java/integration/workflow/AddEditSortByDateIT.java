package integration.workflow;

import IP.TodoListApplication.App.Task;
import IP.TodoListApplication.App.TodoList;
import IP.TodoListApplication.Features.AddTask;
import IP.TodoListApplication.Features.EditTask;
import IP.TodoListApplication.DataSorting.DateSorting;
import org.junit.Before;
import org.junit.Test;

import java.util.Iterator;

import static org.junit.Assert.assertEquals;

public class AddEditSortByDateIT {

@Before
public void setUp() {
    TodoList.tasks.clear();
}

@Test
public void add_editDate_sortByDate_shouldChangeOrder() {

    AddTask addTask = new AddTask();
    EditTask editTask = new EditTask();
    DateSorting dateSorting = new DateSorting();

    addTask.executeAction("1,T1,20-12-2026,todo,P1");
    addTask.executeAction("2,T2,10-12-2026,todo,P1");
    addTask.executeAction("3,T3,15-12-2026,todo,P1");


    editTask.executeAction("1,-,05-05-2026,-,-");

    dateSorting.executeAction("sort");

    Iterator<Task> it = TodoList.tasks.values().iterator();

    assertEquals("1", it.next().getId());
    assertEquals("2", it.next().getId());
    assertEquals("3", it.next().getId());
}
}
