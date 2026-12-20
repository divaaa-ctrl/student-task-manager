
import java.util.Scanner;

public class StudentTaskManager {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("==============================");
        System.out.println("     STUDENT TASK MANAGER");
        System.out.println("==============================");

        System.out.println("1. Add Task");
        System.out.println("2. View Tasks");
        System.out.println("3. Complete Task");
        System.out.println("4. Delete Task");
        System.out.println("5. Exit");

        System.out.print("Enter your choice: ");

        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Add Task selected");
                break;

            case 2:
                System.out.println("View Tasks selected");
                break;

            case 3:
                System.out.println("Complete Task selected");
                break;

            case 4:
                System.out.println("Delete Task selected");
                break;

            case 5:
                System.out.println("Thank you for using the application!");
                break;

            default:
                System.out.println("Invalid choice!");
        }

        sc.close();
    }
}
