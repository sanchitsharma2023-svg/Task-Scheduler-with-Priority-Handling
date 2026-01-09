import java.util.PriorityQueue;
import java.util.Scanner;

public class TaskScheduler {

    private PriorityQueue<Task> taskQueue;
    private Scanner scanner = new Scanner(System.in);

    public TaskScheduler() {
        taskQueue = new PriorityQueue<>(
            (a, b) -> b.getPriority() - a.getPriority()
        );
    }

    public void addTask() {
        System.out.print("Enter Task ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Task Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Task Priority (higher number = higher priority): ");
        int priority = scanner.nextInt();

        System.out.print("Enter Execution Time (ms): ");
        int time = scanner.nextInt();

        taskQueue.add(new Task(id, name, priority, time));
        System.out.println("Task added successfully.\n");
    }

    public void executeTask() {
        if (taskQueue.isEmpty()) {
            System.out.println("No tasks available.\n");
            return;
        }

        Task task = taskQueue.poll();
        System.out.println("Executing Task:");
        System.out.println("ID: " + task.getTaskId());
        System.out.println("Name: " + task.getTaskName());
        System.out.println("Priority: " + task.getPriority());
        System.out.println("Execution Time: " + task.getExecutionTime() + " ms\n");
    }

    public void viewPendingTasks() {
        if (taskQueue.isEmpty()) {
            System.out.println("No pending tasks.\n");
            return;
        }

        System.out.println("Pending Tasks:");
        for (Task task : taskQueue) {
            System.out.println(
                "ID: " + task.getTaskId() +
                ", Name: " + task.getTaskName() +
                ", Priority: " + task.getPriority()
            );
        }
        System.out.println();
    }
}
