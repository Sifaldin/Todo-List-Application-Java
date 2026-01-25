package unit.App;

import IP.TodoListApplication.App.Task;

import org.junit.Test;

import java.time.LocalDate;

import static org.junit.Assert.*;


public class TaskTest {


    @Test
    public void IdTest_correct() {
        Task task = new Task();
        task.setId("1");
        String expected = "1";
        assertEquals(expected, task.getId());

    }



    @Test
    public void TitleTest_correct() {
        Task task = new Task();
        task.setTitle("title1");
        String expected = "title1";
        assertEquals(expected, task.getTitle());
    }

    @Test
    public void DueDateTest_correct() {
        Task task = new Task();
        LocalDate dueDate = LocalDate.of(2026, 12, 12);
        task.setDueDate(dueDate);
        LocalDate expected = LocalDate.of(2026, 12, 12);
        assertEquals(expected, task.getDueDate());
    }


    @Test
    public void StatusTest_correct() {
        Task task = new Task();
        task.setStatus("todo");
        String expected = "todo";
        assertEquals(expected, task.getStatus());

    }

    @Test
    public void ProjectNameTest_correct() {
        Task task = new Task();
        task.setProjectName("Coding");
        String expected = "Coding";
        assertEquals(expected, task.getProjectName());
    }


    @Test
    public void CreateTask_correct(){
        LocalDate date=LocalDate.of(2026,10,20);
        Task task=Task.buildTask("1","title1",date,"in progress","testing");
        assertEquals("1",task.getId());
        assertEquals("title1",task.getTitle());
        assertEquals(LocalDate.of(2026,10,20),task.getDueDate());
        assertEquals("in progress",task.getStatus());
        assertEquals("testing",task.getProjectName());
    }

    @Test
    public void toString_correct(){
        LocalDate date=LocalDate.of(2026,10,20);
        Task task=Task.buildTask("1","title1",date,"in progress","testing");
        String expexted= "1,title1,20-10-2026,in progress,testing";
        assertEquals(expexted,task.toString());

    }

    @Test(expected = IllegalArgumentException.class)
    public void IdTest_ShouldRejectNullId(){
        Task task=new Task();
        task.setId(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void IdTest_ShouldRejectNegativeValue(){
        Task task=new Task();
        task.setId("-1");
    }
    @Test(expected = IllegalArgumentException.class)
    public void titleTest_ShouldRejectEmptyString(){
        Task task=new Task();
        task.setTitle("");
    }

    @Test(expected = IllegalArgumentException.class)
    public void status_shouldRejectIncoherentStatus(){
        Task task=new Task();
        task.setStatus("hello world");
    }
    @Test(expected = IllegalArgumentException.class)
    public void projectName_shouldRejectNullName(){
        Task task=new Task();
        task.setProjectName(null);
    }

    @Test(expected = NullPointerException.class)
    public void toString_nullDueDate_throwsException() {
        Task task = Task.buildTask("1", "title1", null, "in progress", "testing");
        task.toString();
    }

    @Test(expected = IllegalArgumentException.class)
    public void DueDate_shouldRejectPastDates(){
        Task task=new Task();
        LocalDate date=LocalDate.of(1990,12,1);
        task.setDueDate(date);
    }

    @Test(expected = IllegalArgumentException.class)
    public void IdTest_ShouldRejectAlphanumericalID() {
        Task task = new Task();
        task.setId("dhhjfh");
    }







}