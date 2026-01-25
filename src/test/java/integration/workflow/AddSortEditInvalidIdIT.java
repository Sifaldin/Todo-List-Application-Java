package integration.workflow;

import IP.TodoListApplication.App.Task;
import IP.TodoListApplication.App.TodoList;
import IP.TodoListApplication.DataSorting.DateSorting;
import IP.TodoListApplication.Features.AddTask;
import IP.TodoListApplication.Features.EditTask;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import static org.junit.Assert.*;

public class AddSortEditInvalidIdIT {

@Before
public void setUp() {
    TodoList.tasks.clear();
}

@Test
public void add_sort_editInvalidId_shouldNotChangeList() {

    AddTask addTask = new AddTask();
    DateSorting sortTask = new DateSorting();
    EditTask editTask = new EditTask();

    addTask.executeAction("1,T1,20-12-2026,todo,P");
    addTask.executeAction("2,T2,10-12-2026,todo,P");
    addTask.executeAction("3,T3,15-12-2026,todo,P");

    sortTask.executeAction("sort");

    List<String> orderBefore = snapshotOrder();

    try {
        editTask.executeAction("99,NouveauTitre,-,-,-");
        fail("Une exception était attendue pour un ID inexistant");
    } catch (NullPointerException e) {
    }

    List<String> orderAfter = snapshotOrder();

    assertEquals("L'ordre ne doit pas changer", orderBefore, orderAfter);
    assertEquals("La taille ne doit pas changer", 3, TodoList.tasks.size());
}

private List<String> snapshotOrder() {
    List<String> ids = new ArrayList<>();
    Iterator<Task> it = TodoList.tasks.values().iterator();
    while (it.hasNext()) {
        ids.add(it.next().getId());
    }
    return ids;
}
}
