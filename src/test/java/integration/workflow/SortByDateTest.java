package integration.workflow;

import IP.TodoListApplication.App.TodoList;
import IP.TodoListApplication.DataSorting.DateSorting;
import IP.TodoListApplication.Features.AddTask;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;

public class SortByDateTest {

    @Before
    public void setUp() {
        TodoList.tasks.clear();
    }

    @Test
    public void add3_sortByDate_verifySort() {
        AddTask addTask = new AddTask();
        DateSorting dateSorting = new DateSorting();

        addTask.executeAction("1,t1,15-12-2026,todo,P");
        addTask.executeAction("2,t2,10-12-2026,todo,P");
        addTask.executeAction("3,t3,12-12-2026,todo,P");

        dateSorting.executeAction("sort");

        List<String> ids = new ArrayList<>(TodoList.tasks.keySet());
        assertEquals(List.of("2", "3", "1"), ids);
    }
}
