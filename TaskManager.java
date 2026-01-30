
public class TaskManager {
    public static void main(String[] args) {
        System.out.println("Welcome to Task Manager!");
        
        public static void viewTasks() {
            if (tasks.isEmpty()) {
                System.out.println("No tasks available.");
            } else {
                System.out.println("Tasks:");
                for (int i = 0; i < tasks.size(); i++) {
                    System.out.println((i + 1) + ". " + tasks.get(i));
                }
            }
        }

    }
}
