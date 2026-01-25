package integration.workflow;

import IP.TodoListApplication.App.Task;
import IP.TodoListApplication.App.TodoList;
import IP.TodoListApplication.Features.AddTask;
import IP.TodoListApplication.Features.EditTask;
import org.junit.Before;
import org.junit.Test;

import java.time.LocalDate;

import static org.junit.Assert.*;

public class EditInvalidInputIT {

@Before
public void setUp() {
    TodoList.tasks.clear();
}

@Test
public void editWithInvalidDate_shouldThrowException_andKeepStateUnchanged() {

    AddTask add = new AddTask();
    EditTask edit = new EditTask();

    add.executeAction("1,TitreInitial,12-12-2026,todo,Projet1");

    Task before = TodoList.tasks.get("1");
    assertNotNull(before);

    String titleBefore = before.getTitle();
    LocalDate dateBefore = before.getDueDate();
    String statusBefore = before.getStatus();
    String projectBefore = before.getProjectName();

    try {
        edit.executeAction("1,-,14-12-2023,-,-");
        fail("Une exception devait être levée pour une date invalide");
    } catch (RuntimeException e) {

    }

    Task after = TodoList.tasks.get("1");

    assertEquals(titleBefore, after.getTitle());
    assertEquals(dateBefore, after.getDueDate());
    assertEquals(statusBefore, after.getStatus());
    assertEquals(projectBefore, after.getProjectName());
}

@Test
public void editWithEmptyTitle_shouldThrowException_andKeepStateUnchanged() {

    AddTask add = new AddTask();
    EditTask edit = new EditTask();

    add.executeAction("1,TitreInitial,12-12-2026,todo,Projet1");

    Task before = TodoList.tasks.get("1");

    try {
        edit.executeAction("1, ,-,-,-");
        fail("Une exception devait être levée pour un titre vide");
    } catch (IllegalArgumentException e) {

    }

    Task after = TodoList.tasks.get("1");
    assertEquals("TitreInitial", after.getTitle());
}

}
