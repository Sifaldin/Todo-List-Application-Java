package unit.Features;

import IP.TodoListApplication.App.Task;
import IP.TodoListApplication.App.TodoList;
import IP.TodoListApplication.Features.MarkAsDone;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class MarkAsDoneTest {


    @Before
    public void setUp(){
        TodoList.tasks.clear();
    }

    @Test
    public void executeAction_shouldSetStatusToDone_ifTasksExists(){
        Task task=new Task();
        task.setId("1");
        task.setStatus("todo");
        TodoList.tasks.put("1",task);

        MarkAsDone markAsDone=new MarkAsDone();

        markAsDone.executeAction("1");
        assertEquals("Done",TodoList.tasks.get("1").getStatus());

    }


    @Test(expected = NullPointerException.class)
    public void executeActions_shouldshouldThrowException_taskDoesNotExist(){
        MarkAsDone markAsDone=new MarkAsDone();
        markAsDone.executeAction("33333");
    }


}
