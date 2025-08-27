package Jay;

import java.util.*;

public class Bank {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Queue<Object> queue = new LinkedList<>();
        int customerCounter = 1;
        int choice;
        
        do {
            System.out.println("\n--- Bank Queue System ---");
            System.out.println("1. Add customer to queue");
            System.out.println("2. Serve next customer");
            System.out.println("3. View queue");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.print("Enter customer name: ");
                    String name = sc.nextLine();
                    Customer newCustomer = new Customer(name, customerCounter++);
                    queue.add(newCustomer);
                    System.out.println(newCustomer + " added to the queue.");
                    displayQueue(queue);
                    break;

                case 2:
                    if (queue.isEmpty()) {
                        System.out.println("No customers in the queue.");
                    } else {
                        Object served = queue.poll();
                        System.out.println("Serving: " + served);
                        displayQueue(queue);
                    }
                    break;

                case 3:
                    displayQueue(queue);
                    break;

                case 4:
                    System.out.println("Exiting system. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice, try again.");
            }
        } while (choice != 4);

        sc.close();
    }

    private static void displayQueue(Queue<Object> queue) {
        if (queue.isEmpty()) {
            System.out.println("Queue is empty.");
        } else {
            System.out.println("Current Queue:");
            for (Object c : queue) {
                System.out.println(" - " + c);
            }
        }
    }
}
    
        
        
        
    
   
	
	


