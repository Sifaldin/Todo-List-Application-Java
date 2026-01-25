package unit.DataSorting;

import IP.TodoListApplication.App.Task;
import IP.TodoListApplication.App.TodoList;
import IP.TodoListApplication.DataSorting.ProjectSorting;
import org.junit.Before;
import org.junit.Test;

import java.time.LocalDate;
import java.util.Iterator;

import static org.junit.Assert.*;

public class ProjectSortingTest {

    private ProjectSorting projectSorting;

    @Before
    public void setUp() {
        projectSorting = new ProjectSorting();
        TodoList.tasks.clear();
    }

    // Cas nominaux


    @Test
    public void executeAction_shouldSortTasksByProjectNameAlphabetically() {
        Task t1 = Task.buildTask("1", "Tâche A", LocalDate.now(), "todo", "Z");
        Task t2 = Task.buildTask("2", "Tâche B", LocalDate.now(), "todo", "A");
        Task t3 = Task.buildTask("3", "Tâche C", LocalDate.now(), "todo", "M");

        TodoList.tasks.put(t1.getId(), t1);
        TodoList.tasks.put(t2.getId(), t2);
        TodoList.tasks.put(t3.getId(), t3);

        projectSorting.executeAction("sort");

        Iterator<Task> iter = TodoList.tasks.values().iterator();
        assertEquals("2", iter.next().getId());
        assertEquals("3", iter.next().getId());
        assertEquals("1", iter.next().getId());
    }

    // Cas limites

    @Test
    public void executeAction_shouldHandleEmptyList() {
        projectSorting.executeAction("sort");
        assertTrue("La liste doit rester vide", TodoList.tasks.isEmpty());
    }
    @Test(expected = IllegalArgumentException.class)
    public void executeAction_shouldFailWhenProjectNameIsNull() {
        Task valid = Task.buildTask("1", "T1", LocalDate.now(), "todo", "A");
        Task invalid = Task.buildTask("2", "T2", LocalDate.now(), "todo", null);

        TodoList.tasks.put(valid.getId(), valid);
        TodoList.tasks.put(invalid.getId(), invalid);

        projectSorting.executeAction("sort");
    }




}
