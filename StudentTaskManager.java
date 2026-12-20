
import java.util.ArrayList;
import java.util.Scanner;

public class StudentTaskManager {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> tasks = new ArrayList<>();
        ArrayList<Boolean> completed = new ArrayList<>();

        while (true) {

            System.out.println("\n===== STUDENT TASK MANAGER =====");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Complete Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter task name: ");
                    String task = sc.nextLine();

                    tasks.add(task);
                    completed.add(false);

                    System.out.println("Task added successfully!");
                    break;

                case 2:
                    System.out.println("\nYour Tasks:");

                    if (tasks.isEmpty()) {
                        System.out.println("No tasks available.");
                    } else {
                        for (int i = 0; i < tasks.size(); i++) {

                            String status = completed.get(i)
                                    ? "Completed" : "Pending";

                            System.out.println(
                                    (i + 1) + ". " + tasks.get(i)
                                    + " [" + status + "]");
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter task number to complete: ");
                    int completeNumber = sc.nextInt();

                    if (completeNumber >= 1 &&
                        completeNumber <= tasks.size()) {

                        completed.set(completeNumber - 1, true);
                        System.out.println("Task marked as completed!");

                    } else {
                        System.out.println("Invalid task number!");
                    }
                    break;

                case 4:
                    System.out.print("Enter task number to delete: ");
                    int deleteNumber = sc.nextInt();

                    if (deleteNumber >= 1 &&
                        deleteNumber <= tasks.size()) {

                        tasks.remove(deleteNumber - 1);
                        completed.remove(deleteNumber - 1);

                        System.out.println("Task deleted successfully!");

                    } else {
                        System.out.println("Invalid task number!");
                    }
                    break;

                case 5:
                    System.out.println("Thank you for using the application!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
