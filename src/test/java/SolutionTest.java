import org.junit.Assert;
import org.junit.Test;

import javax.annotation.processing.SupportedAnnotationTypes;
import java.util.ArrayList;
import java.util.List;

public class SolutionTest {
    @Test
    public void test1 () {
        List<List<Integer>> tasks = new ArrayList<>();
        tasks.add(new ArrayList<>(List.of(1, 101, 8)));
        tasks.add(new ArrayList<>(List.of(2, 102, 20)));
        tasks.add(new ArrayList<>(List.of(3, 103, 5)));

        TaskManager taskManager = new TaskManager(tasks);
        taskManager.add(4, 104,5);
        taskManager.edit(102, 9);
        Assert.assertEquals(2, taskManager.execTop());
        taskManager.rmv(101);
        taskManager.add(50, 101, 8);
        Assert.assertEquals(50, taskManager.execTop());


    }
}
