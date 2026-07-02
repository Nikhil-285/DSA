import java.util.Scanner;

public class PriorityQueueDemo {

    // INSERT ELEMENT
    static int insert(int[] data, int[] priority, int rear, int value, int pr) {
        rear++;
        data[rear] = value;
        priority[rear] = pr;
        return rear;
    }

    // DISPLAY ASCENDING PRIORITY
    static void displayAscending(int[] data, int[] priority, int rear) {

        if (rear == -1) {
            System.out.println("Queue is Empty");
            return;
        }

        System.out.println("Ascending Priority Order:");

        for (int p = 1; p <= 10; p++) {
            for (int i = 0; i <= rear; i++) {
                if (priority[i] == p) {
                    System.out.println("Element = " + data[i] +
                            " Priority = " + priority[i]);
                }
            }
        }
    }

    // DISPLAY DESCENDING PRIORITY
    static void displayDescending(int[] data, int[] priority, int rear) {

        if (rear == -1) {
            System.out.println("Queue is Empty");
            return;
        }

        System.out.println("Descending Priority Order:");

        for (int p = 10; p >= 1; p--) {
            for (int i = 0; i <= rear; i++) {
                if (priority[i] == p) {
                    System.out.println("Element = " + data[i] +
                            " Priority = " + priority[i]);
                }
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int size = 100;

        int[] data = new int[size];
        int[] priority = new int[size];

        int rear = -1;

        int choice;

        do {

            System.out.println("\n1. Insert");
            System.out.println("2. Display Ascending");
            System.out.println("3. Display Descending");
            System.out.println("4. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    if (rear == size - 1) {
                        System.out.println("Queue Overflow");
                    } else {

                        System.out.print("Enter Element: ");
                        int value = sc.nextInt();

                        System.out.print("Enter Priority (1-10): ");
                        int pr = sc.nextInt();

                        rear = insert(data, priority, rear, value, pr);

                        System.out.println("Element Inserted");
                    }

                    break;

                case 2:
                    displayAscending(data, priority, rear);
                    break;

                case 3:
                    displayDescending(data, priority, rear);
                    break;

                case 4:
                    System.out.println("Program Ended");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 4);

        sc.close();
    }
}
