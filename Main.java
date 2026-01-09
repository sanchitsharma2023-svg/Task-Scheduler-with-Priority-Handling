import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        TaskScheduler scheduler = new TaskScheduler();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("====== Task Scheduler System ======");
            System.out.println("1. Add Task");
            System.out.println("2. Execute Highest Priority Task");
            System.out.println("3. View Pending Tasks");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    scheduler.addTask();
                    break;
                case 2:
                    scheduler.executeTask();
                    break;
                case 3:
                    scheduler.viewPendingTasks();
                    break;
                case 4:
                    System.out.println("Exiting Task Scheduler...");
                    break;
                default:
                    System.out.println("Invalid choice.\n");
            }

        } while (choice != 4);

        scanner.close();
    }
}
