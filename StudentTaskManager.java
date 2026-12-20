
import java.util.ArrayList;
import java.util.Scanner;

public class StudentTaskManager {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> tasks = new ArrayList<>();

        int choice;

        while (true) {

            System.out.println("\n==============================");
            System.out.println("     STUDENT TASK MANAGER");
            System.out.println("==============================");

            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Complete Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter task name: ");
                    String task = sc.nextLine();

                    tasks.add(task);

                    System.out.println("Task added successfully!");
                    break;

                case 2:
                    System.out.println("\nYour Tasks:");

                    if (tasks.isEmpty()) {
                        System.out.println("No tasks available.");
                    } else {
                        for (int i = 0; i < tasks.size(); i++) {
                            System.out.println((i + 1) + ". " + tasks.get(i));
                        }
                    }
                    break;

                case 3:
                    System.out.println("Complete Task feature coming soon!");
                    break;

                case 4:
                    System.out.println("Delete Task feature coming soon!");
                    break;

                case 5:
                    System.out.println("Thank you for using the application!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again!");
            }
        }
    }
}
