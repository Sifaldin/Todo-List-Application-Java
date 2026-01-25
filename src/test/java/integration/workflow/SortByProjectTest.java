package integration.workflow;

import IP.TodoListApplication.App.TodoList;
import IP.TodoListApplication.DataSorting.ProjectSorting;
import IP.TodoListApplication.Features.AddTask;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;

public class SortByProjectTest {
    @Before
    public void setUp() {

        TodoList.tasks.clear();
    }

    @Test
    public void add3_sortByProject_verifySort() {
        AddTask addTask = new AddTask();
        ProjectSorting projectSorting = new ProjectSorting();

        addTask.executeAction("1,t1,12-12-2026,todo,Zproj");
        addTask.executeAction("2,t2,12-12-2026,todo,Aproj");
        addTask.executeAction("3,t3,12-12-2026,todo,Mproj");

        projectSorting.executeAction("sort");

        List<String> ids = new ArrayList<>(TodoList.tasks.keySet());
        assertEquals(List.of("2", "3", "1"), ids);
    }
}
