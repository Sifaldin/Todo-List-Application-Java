package unit.Features;

import IP.TodoListApplication.App.Task;
import IP.TodoListApplication.App.TodoList;
import IP.TodoListApplication.Features.RemoveTask;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class RemoveTaskTest {

    @Before
    public void setUp(){
        TodoList.tasks.clear();
    }

    @Test
    public void executeActions_removeTask_IdExists(){
        Task task=new Task();
        task.setId("1");
        TodoList.tasks.put("1",task);
        RemoveTask removeTask=new RemoveTask();
        removeTask.executeAction("1");
        assertEquals(0,TodoList.tasks.size());
    }

    @Test
    public void executeActions_removeTask_IdDoesNotExist(){
        Task task=new Task();
        task.setId("1");
        TodoList.tasks.put("1",task);
        RemoveTask removeTask=new RemoveTask();
        removeTask.executeAction("555");
        assertTrue(TodoList.tasks.containsKey("1"));

    }


}
