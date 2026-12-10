import java.util.Scanner;

public class prog2{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Taking user input
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter a number (N): ");
        int n = sc.nextInt();

        // 2. Processing with a loop
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }

        // 3. Printing output
        System.out.println("\nHello, " + name + "!");
        System.out.println("The sum of numbers from 1 to " + n + " is: " + sum);

        sc.close();
    }
}
