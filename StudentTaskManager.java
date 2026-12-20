
import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

public class StudentTaskManager {

    static ArrayList<String> tasks = new ArrayList<>();
    static ArrayList<Boolean> completed = new ArrayList<>();

    static final String FILE_NAME = "tasks.txt";

    // Load saved tasks
    public static void loadTasks() {

        try (BufferedReader reader =
                new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split("\\|", 2);

                if (parts.length == 2) {
                    tasks.add(parts[0]);
                    completed.add(Boolean.parseBoolean(parts[1]));
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("No previous tasks found.");
        } catch (IOException e) {
            System.out.println("Error loading tasks.");
        }
    }

    // Save tasks
    public static void saveTasks() {

        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (int i = 0; i < tasks.size(); i++) {

                writer.write(tasks.get(i) + "|" + completed.get(i));
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving tasks.");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        loadTasks();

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

                    saveTasks();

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
                        saveTasks();

                        System.out.println("Task completed!");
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

                        saveTasks();

                        System.out.println("Task deleted!");
                    } else {
                        System.out.println("Invalid task number!");
                    }
                    break;

                case 5:
                    saveTasks();
                    System.out.println("Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
