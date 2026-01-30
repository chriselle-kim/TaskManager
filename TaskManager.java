
import java.util.ArrayList;

public class TaskManager {
    private static ArrayList<String> tasks = new ArrayList<>();

    public static void addTask(String task) {
        tasks.add(task);
        System.out.println("Task '" + task + "' added successfully!");
    }
}

