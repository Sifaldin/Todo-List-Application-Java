package unit.DataSorting;

import IP.TodoListApplication.App.Task;
import IP.TodoListApplication.App.TodoList;
import IP.TodoListApplication.DataSorting.DateSorting;
import org.junit.Before;
import org.junit.Test;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Iterator;

import static org.junit.Assert.*;

public class DateSortingTest {
    @Before
    public void setUp() {
        TodoList.tasks.clear();
    }

    @Test
    public void isDateValid_shouldReturnTrueForValidDate() {
        assertTrue(DateSorting.isDateValid("dd-MM-yyyy", "12-12-2026"));
    }

    @Test
    public void isDateValid_shouldReturnFalseForInvalidDate() {
        assertFalse(DateSorting.isDateValid("dd-MM-yyyy", "32-01-2026"));
        assertFalse(DateSorting.isDateValid("dd-MM-yyyy", "13-13-2026"));

        assertFalse(DateSorting.isDateValid("dd-MM-yyyy", "12/12/2026"));
    }

    @Test(expected = NullPointerException.class)
    public void isDateValid_shouldThrowNullPointerException_whenValueIsNull() {
        DateSorting.isDateValid("dd-MM-yyyy", null);
    }

    @Test
    public void convertDateToString_shouldFormatDateCorrectly() {
        LocalDate dueDate = LocalDate.of(2026, 10, 13);
        assertEquals("13-10-2026", DateSorting.convertDateToString(dueDate, "dd-MM-yyyy"));
    }

    @Test(expected = NullPointerException.class)
    public void convertDateToString_shouldThrowNullPointerException_whenDateIsNull() {
        DateSorting.convertDateToString(null, "dd-MM-yyyy");
    }

    @Test
    public void parseDate_shouldParseValidDate() {
        assertEquals(LocalDate.of(2026, 10, 10),
                DateSorting.parseDate("dd-MM-yyyy", "10-10-2026"));
    }

    @Test(expected = DateTimeParseException.class)
    public void parseDate_shouldThrowExceptionForInvalidFormat() {
        DateSorting.parseDate("dd-MM-yyyy", "2026/12/12");
    }

    @Test
    public void executeAction_shouldSortTasksByDueDate() {
        Task task1 = Task.buildTask("1", "Tâche Tard", LocalDate.of(2026, 12, 1), "todo", "proj");
        Task task2 = Task.buildTask("2", "Tâche Tôt", LocalDate.of(2026, 10, 30), "todo", "proj");

        TodoList.tasks.clear();
        TodoList.tasks.put(task1.getId(), task1);
        TodoList.tasks.put(task2.getId(), task2);

        new DateSorting().executeAction("sort");

        Iterator<Task> iter = TodoList.tasks.values().iterator();
        assertEquals("La tâche la plus ancienne (2026-10-30) devrait être première", "2", iter.next().getId());
        assertEquals("La tâche la plus lointaine (2026-12-01) devrait être deuxième", "1", iter.next().getId());
    }


}
